package com.app.quiz_application.configuration;

import com.app.quiz_application.service.QuizUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    private final QuizUserDetailsService userDetailsService;

    public WebSecurityConfig(QuizUserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((requests) -> requests
                // Permite ver /registro y los archivos estáticos
                .requestMatchers("/register", "/css/**", "/js/**").permitAll()
                // Solo ADMIN puede agregar de preguntas
                .requestMatchers("/admin/**").hasRole("ADMIN")
                // Cualquier otra ruta requiere estar logueado
                .anyRequest().authenticated()
            ).formLogin((form) -> form
                .loginPage("/login") // Página de login
                .defaultSuccessUrl("/home", true) // A donde ir tras loguearse
                .permitAll()
            ).logout((logout) -> logout.permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}