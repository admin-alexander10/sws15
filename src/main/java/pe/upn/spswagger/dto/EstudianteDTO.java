package pe.upn.spswagger.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos del estudiante")
public class EstudianteDTO {

    @Schema(description = "ID único del estudiante", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 8, max = 8, message = "El DNI debe tener exactamente 8 dígitos")
    @Pattern(regexp = "\\d{8}", message = "El DNI solo debe contener números")
    @Schema(description = "DNI del estudiante", example = "74125896")
    private String dni;

    @NotBlank(message = "El apellido paterno es obligatorio")
    @Size(max = 100, message = "El apellido paterno no debe superar los 100 caracteres")
    @Schema(description = "Apellido paterno del estudiante", example = "Cerna")
    private String apellidoPaterno;

    @NotBlank(message = "El apellido materno es obligatorio")
    @Size(max = 100, message = "El apellido materno no debe superar los 100 caracteres")
    @Schema(description = "Apellido materno del estudiante", example = "Sanchez")
    private String apellidoMaterno;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 150, message = "Los nombres no deben superar los 150 caracteres")
    @Schema(description = "Nombres del estudiante", example = "Standy Omar Alexander")
    private String nombres;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe tener un formato válido")
    @Size(max = 200, message = "El correo no debe superar los 200 caracteres")
    @Schema(description = "Correo electrónico del estudiante", example = "standy.cerna@upn.pe")
    private String correo;

    // --- CONSTRUCTOR VACÍO ---
    public EstudianteDTO() {
    }

    // --- CONSTRUCTOR CON TODOS LOS CAMPOS ---
    public EstudianteDTO(Long id, String dni, String apellidoPaterno, String apellidoMaterno, String nombres, String correo) {
        this.id = id;
        this.dni = dni;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.nombres = nombres;
        this.correo = correo;
    }

    // --- GETTERS AND SETTERS ---

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getApellidoPaterno() { return apellidoPaterno; }
    public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }

    public String getApellidoMaterno() { return apellidoMaterno; }
    public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}