package com.ejemplo.practicaWeb.service;

import com.ejemplo.practicaWeb.model.Estudiante;
import com.ejemplo.practicaWeb.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstudianteServiceImpl implements EstudianteService {
    @Autowired
    private EstudianteRepository estudianteRepository;

    @Override
    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    @Override
    public Estudiante obtenerPorId(Integer id) {
        return estudianteRepository.findById(id).orElse(null);
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        estudianteRepository.deleteById(id);
    }

    @Override
    public List<Estudiante> listarPorCurso(Integer idCurso) {
        return estudianteRepository.findByCursoIdCurso(idCurso);
    }
}