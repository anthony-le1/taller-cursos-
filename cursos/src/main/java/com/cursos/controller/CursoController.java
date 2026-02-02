package com.cursos.controller;

import com.cursos.dto.CursoRequestDTO;
import com.cursos.dto.CursoResponseDTO;
import com.cursos.service.ICursoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier origen
public class CursoController {

    private final ICursoService cursoService;

    public CursoController(ICursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping("/crear")
    public CursoResponseDTO crearCurso(@RequestBody CursoRequestDTO cursoDTO) {
        return cursoService.crearCurso(cursoDTO);
    }

    @GetMapping("/traer")
    public List<CursoResponseDTO> obtenerCursos() {
        return cursoService.obtenerCursos();
    }

    @GetMapping("/traer/{idEstudiante}")
    public List<CursoResponseDTO> obtenerCursosPorEstudiante(@PathVariable String idEstudiante) {
        return cursoService.obtenerCursosPorEstudiante(idEstudiante);
    }

    @GetMapping("/buscar")
    public List<CursoResponseDTO> obtenerCursoPorNombre(@RequestParam String nombre) {
        return cursoService.obtenerCursoPorNombre(nombre);
    }

    @PutMapping("/editar/{id}")
    public CursoResponseDTO actualizarCurso(@PathVariable Long id, @RequestBody CursoRequestDTO cursoDTO) {
        return cursoService.actualizarCurso(id, cursoDTO);
    }
}
