package com.ejemplo.practicaWeb.service;

import java.util.List;
import com.ejemplo.practicaWeb.model.Estudiante;


public interface EstudianteService {
    Estudiante guardar(Estudiante estudiante);
    List<Estudiante> listarTodos();
    Estudiante obtenerPorId(Integer id);
    void eliminar(Integer id);
    List<Estudiante> listarPorCurso(Integer idCurso);
}