package pe.com.sisevaluacion.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class UsuarioRequestDTO {
	@NotBlank(message = "El sexo es obligatorio")
	@Pattern(regexp = "[MF]", message = "El sexo debe ser M o F")
	private String sexo;

	@NotBlank(message = "El nombre es obligatorio")
	@Size(max = 40, message = "El nombre no puede exceder 40 caracteres")
	private String nombre;

	@Size(max = 40, message = "El segundo nombre no puede exceder 40 caracteres")
	private String segundoNombre;

	@NotBlank(message = "El apellido paterno es obligatorio")
	@Size(max = 40, message = "El apellido paterno no puede exceder 40 caracteres")
	private String apellidoPaterno;

	@Size(max = 40, message = "El apellido materno no puede exceder 40 caracteres")
	private String apellidoMaterno;

	@Size(max = 13, message = "El teléfono no puede exceder 13 caracteres")
	private String telefono;

	@NotNull(message = "El tipo de documento es obligatorio")
	private Short tipoDocumentoId;

	@NotBlank(message = "El número de documento es obligatorio")
	@Size(max = 15, message = "El número de documento no puede exceder 15 caracteres")
	private String numeroDocumento;

	@NotBlank(message = "El email es obligatorio")
	@Email(message = "El formato del email no es válido")
	@Size(max = 40, message = "El email no puede exceder 40 caracteres")
	private String email;

	@NotBlank(message = "La contraseña es obligatoria")
	@Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
	private String password;

	@NotNull(message = "El rol es obligatorio")
	private Short rolId;
}