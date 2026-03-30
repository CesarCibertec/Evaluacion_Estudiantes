package com.evaluacion.servicio;

import com.evaluacion.modelo.Curso;
import com.evaluacion.modelo.Estudiante;
import com.evaluacion.repositorio.CursoRepository;

import java.util.List;

public class MatriculaService {

    private CursoRepository cursoRepository;

    public MatriculaService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public boolean matricular(Estudiante estudiante, List<Curso> cursos) {

        for (Curso curso : cursos) {
            if (!cursoRepository.hayVacantes(curso.getNombre())) {
                return false;
            }
        }

        return true;
    }
}