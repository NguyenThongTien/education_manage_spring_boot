package com.example.education_manage.seeder;

import com.example.education_manage.entity.Roles;
import com.example.education_manage.repository.RolesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RolesSeeder implements CommandLineRunner {
// class này được tạo ra để khởi tạo các giá trị trong DB bảng Roles
    // nếu mà trong bảng roles không có phần tử nào thì sẽ khởi tạo.
    private final RolesRepository roleRepository;

    @Override
    public void run(String... args) {
        if (roleRepository.count() == 0) {
            roleRepository.save(new Roles(null, "USER"));
            roleRepository.save(new Roles(null, "MANAGER"));
            roleRepository.save(new Roles(null, "ADMIN"));
        }
    }
}
