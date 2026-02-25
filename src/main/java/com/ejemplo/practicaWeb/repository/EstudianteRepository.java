package com.ejemplo.practicaWeb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ejemplo.practicaWeb.model.Estudiante;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Integer> {
    List<Estudiante> findByCursoIdCurso(Integer idCurso);
}