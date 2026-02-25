package com.ejemplo.practicaWeb.service;


import com.ejemplo.practicaWeb.model.Curso;
import com.ejemplo.practicaWeb.repository.CursoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class CursoServiceImpl implements CursoService {
    @Autowired
    private CursoRepository cursoRepository;

    @Override
    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    @Override
    public Curso obtenerPorId(Integer id) {
        return cursoRepository.findById(id).orElse(null);
    }
    
    @Override
    public Curso guardar(Curso curso) {
        return cursoRepository.save(curso);
  }
    
    @Override
    public void eliminar(Integer id) {
        cursoRepository.deleteById(id);
 }
}