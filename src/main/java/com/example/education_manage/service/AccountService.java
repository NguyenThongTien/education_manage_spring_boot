package com.example.education_manage.service;

import com.example.education_manage.dto.response.UserDTO;
import com.example.education_manage.entity.User;
import com.example.education_manage.mapper.UserMapper;
import com.example.education_manage.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountService {
    UserRepository userRepository;

    public UserDTO getInfoUser(Long userId){
//        var user = userRepository.findById(infoUserRequest.getUserId());
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserMapper.toDTO(user);
    }
}
