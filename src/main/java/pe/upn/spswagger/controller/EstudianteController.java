package pe.upn.spswagger.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.upn.spswagger.dto.EstudianteDTO;
import pe.upn.spswagger.service.EstudianteService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@Tag(
    name = "Estudiantes",
    description = "Operaciones CRUD para la gestión de estudiantes de la UPN"
)
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    @Operation(
        summary = "Listar todos los estudiantes",
        description = "Retorna la lista completa de todos los estudiantes registrados en el sistema"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Lista obtenida exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstudianteDTO.class)
            )
        )
    })
    public ResponseEntity<List<EstudianteDTO>> listarTodos() {
        return ResponseEntity.ok(estudianteService.listarTodos());
    }
    @GetMapping("/paginado")
    @Operation(
        summary = "Listar estudiantes con paginación",
        description = "Retorna los estudiantes de forma paginada. Usa 'page' para el número de página (inicia en 0) y 'size' para la cantidad de registros por página"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Página de estudiantes obtenida exitosamente",
            content = @Content(mediaType = "application/json")
        )
    })
    public ResponseEntity<Page<EstudianteDTO>> listarPaginado(
            @Parameter(description = "Número de página (inicia en 0)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Cantidad de registros por página", example = "5")
            @RequestParam(defaultValue = "5") int size,
            @Parameter(description = "Campo por el que ordenar", example = "apellidoPaterno")
            @RequestParam(defaultValue = "apellidoPaterno") String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return ResponseEntity.ok(estudianteService.listarPaginado(pageable));
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Buscar estudiante por ID",
        description = "Retorna un estudiante específico según su ID generado automáticamente"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Estudiante encontrado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstudianteDTO.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "No se encontró ningún estudiante con ese ID",
            content = @Content
        )
    })
    public ResponseEntity<EstudianteDTO> buscarPorId(
            @Parameter(
                description = "ID único del estudiante",
                example = "1",
                required = true
            )
            @PathVariable Long id) {
        try {
            return ResponseEntity.ok(estudianteService.buscarPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/dni/{dni}")
    @Operation(
        summary = "Buscar estudiante por DNI",
        description = "Retorna un estudiante específico según su número de DNI (8 dígitos)"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Estudiante encontrado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstudianteDTO.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "No se encontró ningún estudiante con ese DNI",
            content = @Content
        )
    })
    public ResponseEntity<EstudianteDTO> buscarPorDni(
            @Parameter(
                description = "DNI del estudiante (exactamente 8 dígitos numéricos)",
                example = "74125896",
                required = true
            )
            @PathVariable String dni) {
        try {
            return ResponseEntity.ok(estudianteService.buscarPorDni(dni));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    @Operation(
        summary = "Registrar nuevo estudiante",
        description = "Crea un nuevo estudiante en el sistema. El DNI y el correo deben ser únicos"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Estudiante registrado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstudianteDTO.class),
                examples = @ExampleObject(
                    value = """
                        {
                          "dni": "74125896",
                          "apellidoPaterno": "Cerna",
                          "apellidoMaterno": "Sanchez",
                          "nombres": "Standy Omar Alexander",
                          "correo": "standy.cerna@upn.pe"
                        }
                        """
                )
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "El DNI o correo ya está registrado en el sistema",
            content = @Content(mediaType = "text/plain")
        )
    })
    public ResponseEntity<?> guardar(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Datos del estudiante a registrar",
                required = true,
                content = @Content(
                    schema = @Schema(implementation = EstudianteDTO.class),
                    examples = @ExampleObject(
                        value = """
                            {
                              "dni": "74125896",
                              "apellidoPaterno": "Cerna",
                              "apellidoMaterno": "Sanchez",
                              "nombres": "Standy Omar Alexander",
                              "correo": "standy.cerna@upn.pe"
                            }
                            """
                    )
                )
            )
            @Valid @RequestBody EstudianteDTO dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(estudianteService.guardar(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Actualizar datos de un estudiante",
        description = "Actualiza todos los campos de un estudiante existente según su ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Estudiante actualizado exitosamente",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = EstudianteDTO.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "No se encontró ningún estudiante con ese ID",
            content = @Content
        )
    })
    public ResponseEntity<?> actualizar(
            @Parameter(
                description = "ID del estudiante a actualizar",
                example = "1",
                required = true
            )
            @PathVariable Long id,
            @Valid @RequestBody EstudianteDTO dto) {
        try {
            return ResponseEntity.ok(estudianteService.actualizar(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Eliminar un estudiante",
        description = "Elimina permanentemente un estudiante del sistema según su ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Estudiante eliminado exitosamente",
            content = @Content
        ),
        @ApiResponse(
            responseCode = "404",
            description = "No se encontró ningún estudiante con ese ID",
            content = @Content
        )
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(
                description = "ID del estudiante a eliminar",
                example = "1",
                required = true
            )
            @PathVariable Long id) {
        try {
            estudianteService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}