package com.app.quiz_application.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.quiz_application.model.User;

import java.util.HashMap;
import java.util.Map;

@Service
public class QuizUserDetailsService implements UserDetailsService {

    // Estructura de datos para almacenar usuarios en memoria
    private final Map<String, User> users = new HashMap<>();
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Buscamos al usuario dentro del map
        User user = users.get(username);

        if (user == null) {
            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
        }

        // Retornamos el objeto UserDetails para Spring Security
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword()) // Ya va encriptada
                .roles(user.getRole())  // Spring añade ROLE_ automáticamente
                .build();
    }

    public void registerUser(String username, String email, String password, String role) throws Exception {
        if (users.containsKey(username)) {
            throw new Exception("El username ya existe.");
        }

        // Encripta la contraseña antes de guardarla
        String encodedPassword = passwordEncoder.encode(password);

        // Crea la instancia del modelo User con los 4 campos
        User newUser = new User(username, email, encodedPassword, role);

        // Guarda en el map
        users.put(username, newUser);
    }
}