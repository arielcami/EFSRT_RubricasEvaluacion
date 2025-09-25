package pe.com.sisevaluacion.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UsuarioResponseDTO {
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
	private String mensaje;
}