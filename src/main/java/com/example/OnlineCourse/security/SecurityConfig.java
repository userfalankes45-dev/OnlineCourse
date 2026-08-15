package com.example.OnlineCourse.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomUserDetailService customUserDetailService;
    private final CustomLogoutSuccessHandler customLogoutSuccessHandler;
    private final TwoFactorAuthenticationSuccessHandler twoFactorAuthenticationSuccessHandler;
    private final PasswordEncoder passwordEncoder;


    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(customUserDetailService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/profile", "/profile/**").authenticated();
                    auth.requestMatchers("/dashboard", "/dashboard/**").hasAnyRole("ADMIN", "TEACHER");
                    auth.anyRequest().permitAll();
                })
                .formLogin(form -> {
                    form.loginPage("/login");
                    form.successHandler(twoFactorAuthenticationSuccessHandler);
                    form.permitAll();
                })
                .logout(logout -> {
                    logout.logoutSuccessHandler(customLogoutSuccessHandler);
                });

        http.authenticationProvider(authenticationProvider());

        return http.build();
    }
}