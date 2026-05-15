package com.example.peliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.peliculas.entity.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String>{
    boolean existsByEmail(String email);
    Usuario findByEmailAndPassword(String email, String password);

}
