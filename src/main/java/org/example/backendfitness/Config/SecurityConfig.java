package org.example.backendfitness.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authz -> authz
                        .anyRequest().permitAll() // Permite accesul la toate endpoint-urile
                )
                .csrf(csrf -> csrf.disable()) // Dezactivează CSRF
                .formLogin(form -> form.disable()) // Dezactivează form login
                .httpBasic(basic -> basic.disable()); // Dezactivează HTTP Basic Auth

        return http.build();
    }
}