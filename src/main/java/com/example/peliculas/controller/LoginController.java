package com.example.peliculas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.peliculas.entity.Usuario;
import com.example.peliculas.service.UsuarioService;

import jakarta.validation.Valid;

@Controller
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;
    
    @GetMapping("/login")
	public String mostrarLogin(@RequestParam(required = false) String error, Model model) {

        if(error!=null){
            model.addAttribute("error","Usuario o contraseña incorrecta");
        }
		return "login";
	}

    @GetMapping("/registro")
    public String registro(Model model) {
        model.addAttribute("usuario",new Usuario());
        return "registro";
    }

    @PostMapping("/registro")
    public String registroPost(@Valid @ModelAttribute Usuario usuario, BindingResult result) {
        if (result.hasErrors()){
            return "registro";
        }
        usuarioService.save(usuario);
        return "redirect:/login";
    }
}
