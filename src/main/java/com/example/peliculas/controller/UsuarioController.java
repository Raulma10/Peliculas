package com.example.peliculas.controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.peliculas.entity.PeliculaRecibida;
import com.example.peliculas.entity.Usuario;
import com.example.peliculas.repository.PeliculaRecibidaRepository;
import com.example.peliculas.service.ActividadService;
import com.example.peliculas.service.PeliculaRecibidaService;
import com.example.peliculas.service.UsuarioService;


@Controller
@RequestMapping("/")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private PeliculaRecibidaService peliculaRecibidaService;
    @Autowired
    private ActividadService actividadService;
    @Autowired
    private PeliculaRecibidaRepository peliculaRecibidaRepo;

    @GetMapping("/mispeliculas")
    public String misPeliculas(Principal principal, Model model) {

        Optional<Usuario> usuarioIniciado = usuarioService.findById(principal.getName());
        Usuario usuario=usuarioIniciado.get();
        if (usuario == null) {
            return "redirect:/login";
        }

        model.addAttribute("peliculas", usuario.getPeliculasFav());

        return "mispeliculas";
    }

    @GetMapping("/mispeliculascompartidas")
    public String compartidas(Principal principal, Model model) {

        Optional<Usuario> usuarioIniciado = usuarioService.findById(principal.getName());
        Usuario usuario=usuarioIniciado.get();
        if (usuario == null) {
            return "redirect:/login";
        }

        List<PeliculaRecibida> recibidas = peliculaRecibidaService.obtenerRecibidas(principal.getName());

        model.addAttribute("recibidas", recibidas);
        return "miscompartidas";
    }

    @PostMapping("/puntuar")
    public String puntuar(@RequestParam Long idRecibida, @RequestParam Integer puntuacion) {

        PeliculaRecibida recibida = peliculaRecibidaRepo.findById(idRecibida).get();

        recibida.setPuntuacion(puntuacion);

        peliculaRecibidaRepo.save(recibida);
        actividadService.registrar(recibida.getReceptor().getNombre()+" ha puntuado la película " + recibida.getPelicula().getTitulo()+" con un "+puntuacion+"/5",recibida.getReceptor().getNombre());
        return "redirect:/mispeliculascompartidas";
    }

    @GetMapping("/mispeliculasenviadas")
    public String enviadas(Model model, Principal principal){
        Optional<Usuario> usuarioIniciado = usuarioService.findById(principal.getName());
        Usuario usuario=usuarioIniciado.get();
        if (usuario == null) {
            return "redirect:/login";
        }

        List<PeliculaRecibida> enviadas= peliculaRecibidaService.obtenerEnviadas(principal.getName());
        model.addAttribute("enviadas", enviadas);
        return "peliculasenviadas";
    }

    @GetMapping("/logout")
    public String logout() {
        return "logout";
    }
}