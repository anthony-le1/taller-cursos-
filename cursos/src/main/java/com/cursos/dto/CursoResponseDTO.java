package com.cursos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CursoResponseDTO {
    private String idEstudiante;
    private String nombre;
    private String modalidad;
    private String fechaFinalizacion;
    private List<String> temasAprendidos;
    private Long idCurso;
}
