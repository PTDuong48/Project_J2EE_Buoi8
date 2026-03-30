package com.example.demo_buoi6.config;

import com.example.demo_buoi6.model.Account;
import com.example.demo_buoi6.model.Role;
import com.example.demo_buoi6.repository.AccountRepository;
import com.example.demo_buoi6.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInitializer {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            System.out.println("--- DATA INITIALIZATION START ---");
            
            // 1. Create Roles if not exist
            Role adminRole = roleRepository.findByName("ROLE_ADMIN");
            if (adminRole == null) {
                adminRole = new Role();
                adminRole.setName("ROLE_ADMIN");
                adminRole = roleRepository.save(adminRole);
                System.out.println("Created ROLE_ADMIN");
            }

            Role userRole = roleRepository.findByName("ROLE_USER");
            if (userRole == null) {
                userRole = new Role();
                userRole.setName("ROLE_USER");
                userRole = roleRepository.save(userRole);
                System.out.println("Created ROLE_USER");
            }

            // 2. Create or Update Admin Account
            Account admin = accountRepository.findByLoginName("admin").orElse(new Account());
            admin.setLogin_name("admin");
            admin.setPassword(passwordEncoder.encode("123456"));
            
            Set<Role> roles = new HashSet<>();
            roles.add(adminRole);
            admin.setRoles(roles);
            
            accountRepository.save(admin);
            System.out.println("Forced reset admin account password to 123456");

            // 3. Create or Update User Account
            Account user1 = accountRepository.findByLoginName("user1").orElse(new Account());
            user1.setLogin_name("user1");
            user1.setPassword(passwordEncoder.encode("123456"));
            
            Set<Role> rolesUser = new HashSet<>();
            rolesUser.add(userRole);
            user1.setRoles(rolesUser);
            
            accountRepository.save(user1);
            System.out.println("Forced reset user1 account password to 123456");

            System.out.println("--- DATA INITIALIZATION END ---");
        };
    }
}
