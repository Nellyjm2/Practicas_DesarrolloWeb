package com.ejemplo.practicaWeb.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ejemplo.practicaWeb.model.Curso;


@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer> {
}