package com.cursos.service;

import com.cursos.dto.CursoRequestDTO;
import com.cursos.dto.CursoResponseDTO;

import java.util.List;

public interface ICursoService {
    CursoResponseDTO crearCurso(CursoRequestDTO cursoDTO);
    List<CursoResponseDTO> obtenerCursos ();
    List<CursoResponseDTO> obtenerCursosPorEstudiante(String idEstudiante);
    List<CursoResponseDTO> obtenerCursoPorNombre(String nombre);
    CursoResponseDTO actualizarCurso(Long id, CursoRequestDTO cursoDTO);

}
