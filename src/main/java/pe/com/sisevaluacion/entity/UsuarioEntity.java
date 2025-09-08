package pe.com.sisevaluacion.entity;

import java.io.Serial;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity(name = "UsuarioEntity")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuario")
public class UsuarioEntity {

	@Serial
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "nombre", length = 100, nullable = false)
	private String nombre;

	@Column(name = "segundo_nombre", length = 100, nullable = false)
	private String segundoNombre;

	@Column(name = "apellido_paterno", length = 100, nullable = false)
	private String apellidoPaterno;

	@Column(name = "apellido_materno", length = 100, nullable = false)
	private String apellidoMaterno;

	@Column(name = "tipo_documento", nullable = false)
	private Byte tipoDocumento;

	@Column(name = "numero_documento", length = 12, nullable = false)
	private String numeroDocumento;

	@Column(name = "rol", length = 20, nullable = false)
	private String rol;
	
	@Column(name = "estado", nullable = false)
	private boolean estado;

}
