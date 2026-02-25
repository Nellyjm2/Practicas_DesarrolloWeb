package com.ejemplo.practicaWeb.controller;

import com.ejemplo.practicaWeb.model.Curso;
import com.ejemplo.practicaWeb.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @Value("${upload.path}")
    private String uploadPath;

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarTodos());
        model.addAttribute("curso", new Curso());
        return "cursos/lista";
    }

    @PostMapping("/guardar")
    public String guardarCurso(@ModelAttribute Curso curso,
                               @RequestParam("imagenFile") MultipartFile imagenFile,
                               RedirectAttributes redirectAttributes) {
        if (!imagenFile.isEmpty()) {
            try {
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                String nombreImagen = System.currentTimeMillis() + "_" + imagenFile.getOriginalFilename();
                Path rutaCompleta = Paths.get(uploadPath + nombreImagen);
                Files.write(rutaCompleta, imagenFile.getBytes());

                curso.setImagen("/uploads/" + nombreImagen);
            } catch (IOException e) {
                e.printStackTrace();
                redirectAttributes.addFlashAttribute("error", "Error al subir la imagen");
            }
        }
        cursoService.guardar(curso);
        redirectAttributes.addFlashAttribute("mensaje", "Curso guardado correctamente");
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    @ResponseBody
    public Curso obtenerCurso(@PathVariable Integer id) {
        return cursoService.obtenerPorId(id);
    }

    @PostMapping("/actualizar")
    public String actualizarCurso(@ModelAttribute Curso curso,
                                  @RequestParam("imagenFile") MultipartFile imagenFile,
                                  RedirectAttributes redirectAttributes) {
        if (!imagenFile.isEmpty()) {
            try {
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) uploadDir.mkdirs();

                String nombreImagen = System.currentTimeMillis() + "_" + imagenFile.getOriginalFilename();
                Path rutaCompleta = Paths.get(uploadPath + nombreImagen);
                Files.write(rutaCompleta, imagenFile.getBytes());

                curso.setImagen("/uploads/" + nombreImagen);
            } catch (IOException e) {
                e.printStackTrace();
                redirectAttributes.addFlashAttribute("¡Ups Error!", "Se ha presentado un error al subir la imagen");
            }
        } else {
            // Mantener imagen existente
            Curso cursoExistente = cursoService.obtenerPorId(curso.getIdCurso());
            if (cursoExistente != null) {
                curso.setImagen(cursoExistente.getImagen());
            }
        }
        cursoService.guardar(curso);
        redirectAttributes.addFlashAttribute("Notificación", "El curso se actualizó de manera exitosa");
        return "redirect:/cursos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        cursoService.eliminar(id);
        redirectAttributes.addFlashAttribute("Notificación", "El Curso se ha eliminado de manera exitosa");
        return "redirect:/cursos";
    }
}