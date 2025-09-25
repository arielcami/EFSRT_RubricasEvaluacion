package pe.com.sisevaluacion.entity.base;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;
import pe.com.sisevaluacion.entity.RolEntity;
import pe.com.sisevaluacion.entity.TipoDocumentoEntity;

@Data
@Entity
@Table(name = "usuario")
public class UsuarioEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "sexo", nullable = false, length = 1)
	private String sexo;

	@Column(name = "nombre", nullable = false, length = 40)
	private String nombre;

	@Column(name = "segundo_nombre", length = 40)
	private String segundoNombre;

	@Column(name = "apellido_paterno", nullable = false, length = 40)
	private String apellidoPaterno;

	@Column(name = "apellido_materno", length = 40)
	private String apellidoMaterno;

	@Column(name = "telefono", length = 13)
	private String telefono;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "tipo_documento", nullable = false)
	private TipoDocumentoEntity tipoDocumento;

	@Column(name = "numero_documento", nullable = false, length = 15)
	private String numeroDocumento;

	@Column(name = "email", nullable = false, length = 40)
	private String email;

	@Column(name = "password", nullable = false, length = 160)
	private String password;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "rol", nullable = false)
	private RolEntity rol;

	@Column(name = "estado", nullable = false)
	private Boolean estado = true;
	
	// ======= AUDITORIA
	
	@Column(name = "creado_en", nullable = false, updatable = false)
	private LocalDateTime creadoEn;
	    
	@Column(name = "actualizado_en", nullable = false)
	private LocalDateTime actualizadoEn;
	
    @PrePersist
    protected void onCreate() {
        this.creadoEn = LocalDateTime.now();
        this.actualizadoEn = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.actualizadoEn = LocalDateTime.now();
    }
}