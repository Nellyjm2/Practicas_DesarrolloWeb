package com.ejemplo.practicaWeb.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.ejemplo.practicaWeb.service.CursoService;
import com.ejemplo.practicaWeb.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class HomeController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("EstudiantesTotales", estudianteService.listarTodos().size());
        model.addAttribute("CursosTotales", cursoService.listarTodos().size());
        model.addAttribute("Cursos", cursoService.listarTodos()); 
        return "index";
    }
}