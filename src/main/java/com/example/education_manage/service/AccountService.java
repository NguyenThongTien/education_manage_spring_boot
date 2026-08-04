package com.example.education_manage.service;

import com.example.education_manage.dto.request.UpdateUserRequest;
import com.example.education_manage.dto.response.UserDTO;
import com.example.education_manage.entity.Subjects;
import com.example.education_manage.entity.User;
import com.example.education_manage.exceptions.AppExceptions;
import com.example.education_manage.exceptions.ErrorCode;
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
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return UserMapper.toDTO(user);
    }

    public UserDTO updateInfoUser(UpdateUserRequest updateUserRequest){
        User updateuser = userRepository.findById(updateUserRequest.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        updateuser.setEmail(updateUserRequest.getEmail());
        updateuser.setLastName(updateUserRequest.getLastName());
//        updateuser.setPhoneNumber(updateUserRequest.getPhoneNumber());
        updateuser.setUsername(updateUserRequest.getUsername());
        updateuser.setFirstName(updateUserRequest.getFirstName());
        updateuser.setBirthDate(updateUserRequest.getBirthDate());

        User user = userRepository.save(updateuser);

        return UserMapper.toDTO(user);
    }
}
