package com.ejemplo.practicaWeb.controller;

import com.ejemplo.practicaWeb.model.Estudiante;
import com.ejemplo.practicaWeb.service.CursoService;
import com.ejemplo.practicaWeb.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public String listarEstudiantes(Model model) {
        model.addAttribute("Estudiantes", estudianteService.listarTodos());
        model.addAttribute("Estudiante", new Estudiante());
        model.addAttribute("Cursos", cursoService.listarTodos());
        return "estudiantes/lista";
    }

    @PostMapping("/Guardar")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante,
                                    @RequestParam("idCurso") Integer idCurso,
                                    RedirectAttributes redirectAttributes) {
        estudiante.setCurso(cursoService.obtenerPorId(idCurso));
        estudianteService.guardar(estudiante);
        redirectAttributes.addFlashAttribute("Notificaión", "El estudiante ha sido almacenado de manera correcta");
        return "redirect:/estudiantes";
    }

    @GetMapping("/editar/{id}")
    @ResponseBody
    public Estudiante obtenerEstudiante(@PathVariable Integer id) {
        return estudianteService.obtenerPorId(id);
    }

    @PostMapping("/actualizar")
    public String actualizarEstudiante(@ModelAttribute Estudiante estudiante,
                                       @RequestParam("idCurso") Integer idCurso,
                                       RedirectAttributes redirectAttributes) {
        estudiante.setCurso(cursoService.obtenerPorId(idCurso));
        estudianteService.guardar(estudiante);
        redirectAttributes.addFlashAttribute("Notificación", "El estudiante se ha actualizado correctamente");
        return "redirect:/estudiantes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        estudianteService.eliminar(id);
        redirectAttributes.addFlashAttribute("Notificación", "El estudiante ha sido eliminado de manera exitosa");
        return "redirect:/estudiantes";
    }
}