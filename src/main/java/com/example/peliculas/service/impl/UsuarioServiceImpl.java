package com.example.peliculas.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.peliculas.entity.Usuario;
import com.example.peliculas.repository.UsuarioRepository;
import com.example.peliculas.service.UsuarioService;

@Service
public class UsuarioServiceImpl implements UsuarioService{

    @Autowired
    private UsuarioRepository usuarioRepo;
    @Autowired
	private PasswordEncoder passwordEncoder;

    @Override
    public List<Usuario> findAll() {
        return usuarioRepo.findAll();    
    }

    @Override
    public void save(Usuario usuario) {
        if (usuarioRepo.existsByEmail(usuario.getEmail())) {
			throw new RuntimeException("El email ya está registrado");
		}
        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuarioRepo.save(usuario);
    }

    @Override
    public void delete(String email) {
        usuarioRepo.deleteById(email);
    }

    @Override
    public Optional<Usuario> findById(String email) {
        return usuarioRepo.findById(email);
    }

    public Usuario login(String email, String password) {
        return usuarioRepo.findByEmailAndPassword(email, password);
    }

    
    
}
