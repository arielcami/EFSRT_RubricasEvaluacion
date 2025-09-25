package pe.com.sisevaluacion.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class UsuarioPatchDTO {
    @Pattern(regexp = "[MF]", message = "El sexo debe ser M o F")
    private String sexo;
    
    @Size(max = 40, message = "El nombre no puede exceder 40 caracteres")
    private String nombre;
    
    @Size(max = 40, message = "El segundo nombre no puede exceder 40 caracteres")
    private String segundoNombre;
    
    @Size(max = 40, message = "El apellido paterno no puede exceder 40 caracteres")
    private String apellidoPaterno;
    
    @Size(max = 40, message = "El apellido materno no puede exceder 40 caracteres")
    private String apellidoMaterno;
    
    @Size(max = 13, message = "El teléfono no puede exceder 13 caracteres")
    private String telefono;
    
    @Email(message = "El formato del email no es válido")
    @Size(max = 40, message = "El email no puede exceder 40 caracteres")
    private String email;
    
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;
    
    private Short tipoDocumentoId;
    private Short rolId;
    private Boolean estado;
}