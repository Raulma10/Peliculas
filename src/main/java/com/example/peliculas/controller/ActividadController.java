package com.example.peliculas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.peliculas.service.ActividadService;


@Controller
public class ActividadController {

    @Autowired
    private ActividadService actividadService;

    @GetMapping("/muro")
    public String muro(Model model) {

        model.addAttribute("actividades", actividadService.obtenerMuro());

        return "muro";
    }
}