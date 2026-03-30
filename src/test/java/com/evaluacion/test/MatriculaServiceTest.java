package com.evaluacion.test;
import com.evaluacion.modelo.Curso;
import com.evaluacion.modelo.Estudiante;
import com.evaluacion.repositorio.CursoRepository;
import com.evaluacion.servicio.MatriculaService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MatriculaServiceTest {

    @Test
    void testMatriculaConVacantes() {

        CursoRepository repoMock = Mockito.mock(CursoRepository.class);
        Mockito.when(repoMock.hayVacantes("Matematica")).thenReturn(true);

        MatriculaService service = new MatriculaService(repoMock);

        Estudiante est = new Estudiante("Juan", false, false);
        Curso curso = new Curso("Matematica", 4, "8-10");

        boolean resultado = service.matricular(est, List.of(curso));

        assertTrue(resultado);
    }

    @Test
    void testMatriculaSinVacantes() {

        CursoRepository repoMock = Mockito.mock(CursoRepository.class);

        // Simulamos que NO hay vacantes
        Mockito.when(repoMock.hayVacantes("Matematica")).thenReturn(false);

        MatriculaService service = new MatriculaService(repoMock);

        Estudiante est = new Estudiante("Juan", false, false);
        Curso curso = new Curso("Matematica", 4, "8-10");

        boolean resultado = service.matricular(est, List.of(curso));

        assertFalse(resultado);
    }
}
