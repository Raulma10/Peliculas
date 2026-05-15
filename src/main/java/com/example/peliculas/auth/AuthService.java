package com.example.peliculas.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.peliculas.entity.Usuario;
import com.example.peliculas.repository.UsuarioRepository;

@Service
public class AuthService {

    private  UsuarioRepository usuarioRepository;
    private  PasswordEncoder passwordEncoder;

    public Usuario register(String nombre, String apellido1,String apellido2, String email, String password){
        if(usuarioRepository.existsByEmail(email)){
            throw new RuntimeException("El email ya está registrado");
        }
        Usuario usuario=Usuario.builder()
        .nombre(nombre)
        .apellido1(apellido1)
        .apellido2(apellido2)
        .email(email)
        .password(passwordEncoder.encode(password))
        .build();

       return usuarioRepository.save(usuario);
    }
}