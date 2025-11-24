package com.librario.config;

import com.librario.model.*;
import com.librario.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import java.util.Set;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, BCryptPasswordEncoder encoder){
        return args -> {
            if(roleRepo.findByName("ROLE_ADMIN").isEmpty()) roleRepo.save(new Role(null,"ROLE_ADMIN"));
            if(roleRepo.findByName("ROLE_LIBRARIAN").isEmpty()) roleRepo.save(new Role(null,"ROLE_LIBRARIAN"));
            if(roleRepo.findByName("ROLE_MEMBER").isEmpty()) roleRepo.save(new Role(null,"ROLE_MEMBER"));

            if(userRepo.findByEmail("admin@librario.com").isEmpty()){
                Role admin = roleRepo.findByName("ROLE_ADMIN").get();
                User u = new User();
                u.setEmail("admin@librario.com");
                u.setName("Admin");
                u.setPassword(encoder.encode("admin123"));
                u.setRoles(Set.of(admin));
                userRepo.save(u);
            }
        };
    }
}
