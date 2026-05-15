package com.example.peliculas.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http
            .csrf(csrf->csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/css/**","/js/**","/imgs/**","/styles.css").permitAll()
                .requestMatchers("/login","/registro").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form->form
                .loginPage("/login")
                .defaultSuccessUrl("/buscar",true)
                .usernameParameter("email")
                .passwordParameter("password")
                .failureUrl("/login?error")
            )
            .logout(logout->logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login")
                .permitAll()
            )
            .sessionManagement(session->session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            );

            return http.build();
    }
}
