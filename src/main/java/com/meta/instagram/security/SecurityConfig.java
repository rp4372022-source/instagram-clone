package com.meta.instagram.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration //to tell spring boot it is config file
@EnableWebSecurity //to tell use my custom flow of filter chain
public class SecurityConfig {
    @Bean //return the obj of filter chain
    public SecurityFilterChain securityFilterChain (HttpSecurity httpSecurity){
        // builder pattern
        return httpSecurity
                .csrf(customizer -> customizer.disable())
                .authorizeHttpRequests(
                        request -> request.
                                anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults()) //default login
                .httpBasic(Customizer.withDefaults()) //for postman
                .build();
    }
}
