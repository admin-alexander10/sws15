package pe.upn.spswagger.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pe.upn.spswagger.dto.EstudianteDTO;
import pe.upn.spswagger.model.Estudiante;
import pe.upn.spswagger.repository.EstudianteRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    private EstudianteDTO toDTO(Estudiante e) {
        EstudianteDTO dto = new EstudianteDTO();
        dto.setId(e.getId());
        dto.setDni(e.getDni());
        dto.setApellidoPaterno(e.getApellidoPaterno());
        dto.setApellidoMaterno(e.getApellidoMaterno());
        dto.setNombres(e.getNombres());
        dto.setCorreo(e.getCorreo());
        return dto;
    }

    private Estudiante toEntity(EstudianteDTO dto) {
        Estudiante e = new Estudiante();
        e.setDni(dto.getDni());
        e.setApellidoPaterno(dto.getApellidoPaterno());
        e.setApellidoMaterno(dto.getApellidoMaterno());
        e.setNombres(dto.getNombres());
        e.setCorreo(dto.getCorreo());
        return e;
    }

    @Override
    public List<EstudianteDTO> listarTodos() {
        return estudianteRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Page<EstudianteDTO> listarPaginado(Pageable pageable) {
        return estudianteRepository.findAll(pageable)
                .map(this::toDTO);
    }

    @Override
    public EstudianteDTO buscarPorId(Long id) {
        Estudiante e = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        return toDTO(e);
    }

    @Override
    public EstudianteDTO buscarPorDni(String dni) {
        Estudiante e = estudianteRepository.findByDni(dni)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con DNI: " + dni));
        return toDTO(e);
    }

    @Override
    public EstudianteDTO guardar(EstudianteDTO dto) {
        if (estudianteRepository.existsByDni(dto.getDni())) {
            throw new RuntimeException("Ya existe un estudiante con DNI: " + dto.getDni());
        }
        if (estudianteRepository.existsByCorreo(dto.getCorreo())) {
            throw new RuntimeException("Ya existe un estudiante con correo: " + dto.getCorreo());
        }
        Estudiante guardado = estudianteRepository.save(toEntity(dto));
        return toDTO(guardado);
    }

    @Override
    public EstudianteDTO actualizar(Long id, EstudianteDTO dto) {
        Estudiante existente = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));

        if (!existente.getDni().equals(dto.getDni()) && estudianteRepository.existsByDni(dto.getDni())) {
            throw new RuntimeException("Ya existe un estudiante con DNI: " + dto.getDni());
        }

        if (!existente.getCorreo().equals(dto.getCorreo()) && estudianteRepository.existsByCorreo(dto.getCorreo())) {
            throw new RuntimeException("Ya existe un estudiante con correo: " + dto.getCorreo());
        }

        existente.setDni(dto.getDni());
        existente.setApellidoPaterno(dto.getApellidoPaterno());
        existente.setApellidoMaterno(dto.getApellidoMaterno());
        existente.setNombres(dto.getNombres());
        existente.setCorreo(dto.getCorreo());

        return toDTO(estudianteRepository.save(existente));
    }

    @Override
    public void eliminar(Long id) {
        if (!estudianteRepository.existsById(id)) {
            throw new RuntimeException("Estudiante no encontrado con ID: " + id);
        }
        estudianteRepository.deleteById(id);
    }
}