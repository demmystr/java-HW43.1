package com.example.Spring_Boot_Security;

import com.example.Spring_Boot_Security.entity.Role;
import com.example.Spring_Boot_Security.entity.User;
import com.example.Spring_Boot_Security.repository.RoleRepository;
import com.example.Spring_Boot_Security.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;

@SpringBootApplication
public class SpringBootSecurityApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootSecurityApplication.class, args);
	}

	@Bean
	public CommandLineRunner seedDefaultUser(RoleRepository roleRepository,
											UserRepository userRepository,
											PasswordEncoder passwordEncoder) {
		return args -> {
			Role userRole = roleRepository.findByName("ROLE_USER")
					.orElseGet(() -> {
						Role role = new Role();
						role.setName("ROLE_USER");
						return roleRepository.save(role);
					});

			if (userRepository.findByEmail("admin@example.com").isEmpty()) {
				User admin = new User();
				admin.setEmail("admin@example.com");
				admin.setName("Admin");
				admin.setPhone("0000000000");
				admin.setPassword(passwordEncoder.encode("password"));
				admin.setRoles(Collections.singleton(userRole));
				userRepository.save(admin);
			}
		};
	}
}
