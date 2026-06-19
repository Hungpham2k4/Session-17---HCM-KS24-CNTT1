package org.rikkei.jwt.config;

import lombok.RequiredArgsConstructor;
import org.rikkei.jwt.entity.Role;
import org.rikkei.jwt.entity.User;
import org.rikkei.jwt.repository.RoleRepository;
import org.rikkei.jwt.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Khởi tạo các Role nếu chưa có
        if (roleRepository.findByName("ROLE_USER").isEmpty()) {
            roleRepository.save(new Role(null, "ROLE_USER"));
        }
        if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
            roleRepository.save(new Role(null, "ROLE_ADMIN"));
        }

        // Khởi tạo tài khoản Admin mặc định
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            
            Role adminRole = roleRepository.findByName("ROLE_ADMIN").get();
            admin.setRoles(Collections.singleton(adminRole));
            
            userRepository.save(admin);
        }
    }
}
