package com.cursos.repository;

import com.cursos.dto.CursoResponseDTO;
import com.cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICursoRepository extends JpaRepository<Curso, Long> {
    List<CursoResponseDTO> findByIdEstudiante(String idEstudiante);
    List<CursoResponseDTO> findByNombreContainingIgnoreCase(String nombre);
}
