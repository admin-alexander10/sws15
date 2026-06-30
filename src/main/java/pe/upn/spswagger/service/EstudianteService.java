package pe.upn.spswagger.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.upn.spswagger.dto.EstudianteDTO;

import java.util.List;

public interface EstudianteService {

    List<EstudianteDTO> listarTodos();

    Page<EstudianteDTO> listarPaginado(Pageable pageable);

    EstudianteDTO buscarPorId(Long id);

    EstudianteDTO buscarPorDni(String dni);

    EstudianteDTO guardar(EstudianteDTO dto);

    EstudianteDTO actualizar(Long id, EstudianteDTO dto);

    void eliminar(Long id);
}