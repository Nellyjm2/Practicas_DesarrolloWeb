package com.ejemplo.practicaWeb.service;

import com.ejemplo.practicaWeb.model.Curso;
import java.util.List;

public interface CursoService {
    List<Curso> listarTodos();
    Curso obtenerPorId(Integer id);
    Curso guardar(Curso curso);
    void eliminar(Integer id);
}