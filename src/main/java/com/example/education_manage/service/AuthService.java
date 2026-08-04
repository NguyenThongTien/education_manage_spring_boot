package com.example.education_manage.service;

import com.example.education_manage.dto.request.LoginRequest;
import com.example.education_manage.dto.request.TokenRequest;
import com.example.education_manage.dto.request.RegisterRequest;
import com.example.education_manage.dto.response.LoginResponse;
import com.example.education_manage.dto.response.AuthenticationResponse;
import com.example.education_manage.dto.response.UserDTO;
import com.example.education_manage.entity.Roles;
import com.example.education_manage.entity.User;
import com.example.education_manage.exceptions.AppExceptions;
import com.example.education_manage.exceptions.ErrorCode;
import com.example.education_manage.mapper.UserMapper;
import com.example.education_manage.repository.InvalidatedTokenRepository;
import com.example.education_manage.repository.RolesRepository;
import com.example.education_manage.repository.UserRepository;
import com.example.education_manage.security.jwt.JwtUtil;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.SignedJWT;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthService {
    UserRepository userRepository;
    JwtUtil jwtUtil;
    InvalidatedTokenRepository invalidatedTokenRepository;
    RolesRepository rolesRepository;

    @NonFinal
    @Value("${jwt.signerKey}")
    protected String SIGNER_KEY;

    @NonFinal
    @Value("${jwt.expiration-refresh}")
    private Long EXPIRATION_TIME_REFRESH;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserDTO register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new AppExceptions(ErrorCode.EMAIL_ALREADY_EXISTS);
        }

        if (userRepository.findByPhoneNumber(request.getPhoneNumber()).isPresent()) {
            throw new AppExceptions(ErrorCode.PHONE_NUMBER_ALREADY_EXISTS);
        }

        // Lấy role mặc định là USER
        Roles role = rolesRepository.findByName("USER");

        // Nếu là số điện thoại đặc biệt thì gán quyền ADMIN
        if ("0985006580".equalsIgnoreCase(request.getPhoneNumber())) {
            role = rolesRepository.findByName("ADMIN");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setBirthDate(request.getBirthDate());
        user.setRole(role);

        User saved = userRepository.save(user);
        return UserMapper.toDTO(saved);
    }

    public LoginResponse login (LoginRequest request){
        User user = userRepository.findByPhoneNumber(request.getPhoneNumber())
                .orElseThrow(() -> new AppExceptions(ErrorCode.USER_EXISTED));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AppExceptions(ErrorCode.INVALID_PASSWORD);
        }

        String token = jwtUtil.generateToken(user);
        UserDTO userDTO = UserMapper.toDTO(user);
        return new LoginResponse(token, userDTO);
    }

    public AuthenticationResponse refreshToken(TokenRequest tokenRequest) throws ParseException, JOSEException {
        SignedJWT signToken = verifyToken(tokenRequest.getToken(), true);
        jwtUtil.inActiveToken(signToken);
        String phoneNumber = signToken.getJWTClaimsSet().getSubject();
        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new AppExceptions(ErrorCode.USER_EXISTED));
        if (user == null) {
            throw new RuntimeException("UNAUTHENTICATED");
        }
        String token = jwtUtil.generateToken(user);
        return AuthenticationResponse.builder().token(token).authenticated(true).build();
    }

    public String logout(TokenRequest request) throws ParseException, JOSEException {
        SignedJWT signToken = verifyTokenForLogout(request.getToken());

        jwtUtil.inActiveToken(signToken);
        return  "logout thanh cong";
    }

    public SignedJWT verifyToken(String token, boolean isRefresh) throws JOSEException, ParseException {
        JWSVerifier verifier = new MACVerifier(SIGNER_KEY.getBytes());
        SignedJWT signedJWT = SignedJWT.parse(token);

        Date expirationTime = isRefresh
                ? new Date(signedJWT
                .getJWTClaimsSet()
                .getIssueTime()
                .toInstant()
                .plus(EXPIRATION_TIME_REFRESH, ChronoUnit.SECONDS)
                .toEpochMilli())
                : signedJWT.getJWTClaimsSet().getExpirationTime();
        boolean verified = signedJWT.verify(verifier);

        if (!(verified && expirationTime.after(new Date()))) {
            throw new RuntimeException("Token is invalid");
        }
        if (invalidatedTokenRepository.existsById(signedJWT.getJWTClaimsSet().getJWTID())) {
            throw new RuntimeException("Token da logout");
        }
        return signedJWT;
    }

    public SignedJWT verifyTokenForLogout(String token)
            throws JOSEException, ParseException {
        SignedJWT signedJWT = SignedJWT.parse(token);
        //  CHỈ parse + verify signature
        JWSVerifier verifier = new MACVerifier(SIGNER_KEY.getBytes());

        if (!signedJWT.verify(verifier)) {
            throw new RuntimeException("Invalid token");
        }
        return signedJWT;
    }

}
