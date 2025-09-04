package com.example.education_manage.controller;
import com.example.education_manage.dto.request.LoginRequest;
import com.example.education_manage.dto.request.TokenRequest;
import com.example.education_manage.dto.request.RegisterRequest;
import com.example.education_manage.dto.response.LoginResponse;
import com.example.education_manage.dto.response.AuthenticationResponse;
import com.example.education_manage.dto.response.UserDTO;
import com.example.education_manage.helper.DataResponse;
import com.example.education_manage.service.AuthService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.ParseException;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthController {
    AuthService authService;

    @PostMapping("/register")
    DataResponse<UserDTO> register(@RequestBody RegisterRequest request){
        var data =  authService.register(request);
        return new DataResponse<>(1000,"success", "Đăng ký thành công!", data);
    }

    @PostMapping("/login")
    DataResponse<LoginResponse> login(@RequestBody LoginRequest request){
        var data =  authService.login(request);
        return new DataResponse<>(1000,"success", "Đăng nhâp thành công!", data);
    }

    @PostMapping("/refresh")
    DataResponse<AuthenticationResponse> refresh(@RequestBody TokenRequest request) throws ParseException, JOSEException {
        var token = authService.refreshToken(request);
        return new DataResponse<>(1000,"success", "Refresh thành công!", token);
    }

    @PostMapping("/logout")
    DataResponse<String> login(@RequestBody TokenRequest request) throws ParseException, JOSEException {

        var data = authService.logout(request);
        return new DataResponse<>(1000,"success", "Logout thành công!", data);
    }

}
