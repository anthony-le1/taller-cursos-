package com.cursos.service;

import com.cursos.dto.CursoRequestDTO;
import com.cursos.dto.CursoResponseDTO;
import com.cursos.model.Curso;
import com.cursos.repository.ICursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService implements ICursoService {
    private final ICursoRepository cursoRepository;

    public CursoService(ICursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Override
    public CursoResponseDTO crearCurso(CursoRequestDTO cursoDTO) {
        Curso curso = new Curso();
        curso.setNombre(cursoDTO.getNombre());
        curso.setModalidad(cursoDTO.getModalidad());
        curso.setFechaFinalizacion(cursoDTO.getFechaFinalizacion());
        curso.setTemasAprendidos(cursoDTO.getTemasAprendidos());
        curso.setIdEstudiante(cursoDTO.getIdEstudiante());

        Curso cursoGuardado = cursoRepository.save(curso);

        return convertirADTO(cursoGuardado);

    }

    @Override
    public List<CursoResponseDTO> obtenerCursos() {
        return cursoRepository.findAll().stream()
                .map(this::convertirADTO)
                .toList();
    }

    @Override
    public List<CursoResponseDTO> obtenerCursosPorEstudiante(String idEstudiante) {
        return cursoRepository.findByIdEstudiante(idEstudiante);
    }

    @Override
    public List<CursoResponseDTO> obtenerCursoPorNombre(String nombre) {
        return cursoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public CursoResponseDTO actualizarCurso(Long id, CursoRequestDTO cursoDTO) {
        Curso cursoExistente = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        // Actualiza los datos [cite: 18]
        cursoExistente.setNombre(cursoDTO.getNombre());
        cursoExistente.setModalidad(cursoDTO.getModalidad());
        cursoExistente.setFechaFinalizacion(cursoDTO.getFechaFinalizacion());
        cursoExistente.setTemasAprendidos(cursoDTO.getTemasAprendidos());
        cursoExistente.setIdEstudiante(cursoDTO.getIdEstudiante());

        return convertirADTO(cursoRepository.save(cursoExistente));
    }

    private CursoResponseDTO convertirADTO(Curso curso) {
        CursoResponseDTO response = new CursoResponseDTO();
        response.setIdCurso(curso.getIdCurso());
        response.setNombre(curso.getNombre());
        response.setModalidad(curso.getModalidad());
        response.setFechaFinalizacion(curso.getFechaFinalizacion());
        response.setTemasAprendidos(curso.getTemasAprendidos());
        response.setIdEstudiante(curso.getIdEstudiante());
        return response;
    }
}
