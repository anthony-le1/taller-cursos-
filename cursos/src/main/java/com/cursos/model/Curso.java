package com.cursos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCurso;
    private String nombre;
    private String modalidad;
    private String fechaFinalizacion;
    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> temasAprendidos;
    private String idEstudiante;

}
