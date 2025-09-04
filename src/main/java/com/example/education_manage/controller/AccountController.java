package com.example.education_manage.controller;

import com.example.education_manage.dto.response.UserDTO;
import com.example.education_manage.helper.DataResponse;
import com.example.education_manage.service.AccountService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountController {
    AccountService accountService;

    @GetMapping("/{userId}")
    DataResponse<UserDTO> getUserById(@PathVariable Long userId) {
        var data =  accountService.getInfoUser(userId);
        return new DataResponse<>(1000,"success", "Lấy user thành công!", data);
    }
}
