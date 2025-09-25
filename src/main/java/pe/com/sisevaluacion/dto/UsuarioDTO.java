package pe.com.sisevaluacion.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class UsuarioDTO {
    private Integer id;
    private String sexo;
    private String nombre;
    private String segundoNombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String telefono;
    private String tipoDocumento;
    private String numeroDocumento;
    private String email;
    private String rol;
    private Boolean estado;
    private LocalDateTime creadoEn;
    private LocalDateTime actualizadoEn;
}