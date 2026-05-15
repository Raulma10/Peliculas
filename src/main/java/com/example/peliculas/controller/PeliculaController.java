package com.example.peliculas.controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.peliculas.dto.PeliculaOmdbDto;
import com.example.peliculas.dto.ResultadoBusquedaDto;
import com.example.peliculas.entity.Pelicula;
import com.example.peliculas.entity.Usuario;
import com.example.peliculas.mapper.PeliculaMapper;
import com.example.peliculas.service.ActividadService;
import com.example.peliculas.service.OmdbService;
import com.example.peliculas.service.PeliculaRecibidaService;
import com.example.peliculas.service.PeliculaService;
import com.example.peliculas.service.UsuarioService;


@Controller
public class PeliculaController {

    @Autowired
    private OmdbService omdbService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private PeliculaService peliculaService;

    @Autowired
    private ActividadService actividadService;
    @Autowired
    private PeliculaRecibidaService peliculaRecibidaService;

    @Autowired
    private PeliculaMapper peliculaMapper;

    @GetMapping("/buscar")
    public String buscar() {
        return "buscarpelicula";
    }

    @GetMapping("/resultado")
    public String resultado(@RequestParam String titulo, Model model) {

        ResultadoBusquedaDto resultado = omdbService.buscarPeliculas(titulo);

        model.addAttribute(
                "peliculas",
                resultado.getPeliculas()
        );
        return "vistaresultado";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String imdbID, Principal principal, Model model) {

        Optional<Usuario> usuarioIniciado = usuarioService.findById(principal.getName());
        Usuario usuario = usuarioService.findById(principal.getName())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if(usuarioIniciado.isEmpty()){
            model.addAttribute("error","Usuario no encontrado");
            return "buscar";
        }
        PeliculaOmdbDto dto = omdbService.buscarPorId(imdbID);

        Pelicula pelicula = peliculaMapper.toEntity(dto);

        Optional<Pelicula> existeId = peliculaService.findById(imdbID);

        if (existeId.isEmpty()) {
            peliculaService.save(pelicula);
        } else {
            pelicula = existeId.get();
        }

        peliculaService.guardarPeliculaUsuario(principal.getName(), imdbID);
        actividadService.registrar(usuario.getNombre() + " ha guardado la película " + pelicula.getTitulo(),usuario.getNombre());
        return "redirect:/buscar";
    }

    @GetMapping("/enviar")
    public String enviar(@RequestParam String id, Model model, Principal principal) {

        List<Usuario> usuarios = usuarioService.findAll();
        String emailActual = principal.getName();
        usuarios = usuarios.stream()
                .filter(u -> !u.getEmail().equals(emailActual))
                .toList();

        model.addAttribute("usuarios", usuarios);
        model.addAttribute("imdbID", id);

        return "enviarpelicula";
    }

    @PostMapping("/enviar")
    public String enviarPelicula(@RequestParam String id, @RequestParam String email, Model model, Principal principal){
        List<Usuario> usuarios = usuarioService.findAll();
        Usuario usuario = usuarioService.findById(principal.getName())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Usuario usuarioEnviar = usuarioService.findById(email)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));


        String emailActual = principal.getName();
        usuarios = usuarios.stream()
                .filter(u -> !u.getEmail().equals(emailActual))
                .toList();

        Pelicula peliculaEnviar=peliculaService.findById(id).orElseThrow(()-> new RuntimeException("Pelicula no encontrada"));
        peliculaRecibidaService.enviarPelicula(principal.getName(), email, peliculaEnviar);
         actividadService.registrar(usuario.getNombre()+" ha compartido la película " + peliculaEnviar.getTitulo()+" con "+usuarioEnviar.getNombre(),usuario.getNombre());
        return "redirect:/buscar";
    }
    
    @GetMapping("/pelicula/detalle")
    public String detalle(@RequestParam String id, Model model, Principal principal) {

        System.out.println("ID recibido: "+id);
        Pelicula pelicula = peliculaService.findById(id).orElseThrow();
        model.addAttribute("pelicula", pelicula);
        return "detalle";
    }
}
