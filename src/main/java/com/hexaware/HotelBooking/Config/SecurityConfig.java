package com.hexaware.HotelBooking.Config;

import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll()   // login/register open
                .requestMatchers("/customer/**").permitAll()
                .requestMatchers("/users/**").permitAll()
                .requestMatchers("/room/**").permitAll()
                .requestMatchers("/hotel/**").permitAll()
                .requestMatchers("/payment/**").permitAll()
                .requestMatchers("/booking/**").permitAll()
                .requestMatchers("/review/**").permitAll()
                .requestMatchers("/refund/**").permitAll()
                .anyRequest().authenticated()
            );

        return http.build();
    }
}