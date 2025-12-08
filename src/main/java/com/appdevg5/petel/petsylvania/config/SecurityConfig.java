package com.appdevg5.petel.petsylvania.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .cors(cors -> cors.disable()) 
            .csrf(csrf -> csrf.disable())
            //.authorizeHttpRequests(auth -> auth.anyRequest().permitAll()); 
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/customers/register", "/api/customers/login", "/api/room/getAllRoom").permitAll()
                
                .anyRequest().authenticated()
            );
        return http.build();
    }
}
