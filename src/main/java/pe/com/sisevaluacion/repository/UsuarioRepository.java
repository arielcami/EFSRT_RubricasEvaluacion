package pe.com.sisevaluacion.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pe.com.sisevaluacion.entity.base.UsuarioEntity;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {

	// ===== MÉTODOS CRUD PERSONALIZADOS =====

	// Crear (ya proporcionado por JpaRepository - save())
	// Listar todos (ya proporcionado por JpaRepository - findAll())
	// Editar todo el objeto (ya proporcionado por JpaRepository - save())

	// Editar solo un campo - estado
	@Modifying
	@Query("UPDATE UsuarioEntity u SET u.estado = :estado WHERE u.id = :id")
	void updateEstado(@Param("id") Integer id, @Param("estado") Boolean estado);

	// Eliminar lógicamente (cambiar estado a false)
	@Modifying
	@Query("UPDATE UsuarioEntity u SET u.estado = false WHERE u.id = :id")
	void deleteLogically(@Param("id") Integer id);

	// ===== MÉTODOS DE CONSULTA POR ESTADO =====

	// Listar solo activos
	List<UsuarioEntity> findByEstadoTrue();

	// Listar solo inactivos
	List<UsuarioEntity> findByEstadoFalse();

	// ===== OPTIONALS (búsquedas exactas - único resultado) =====

	// Buscar por email (exacto)
	Optional<UsuarioEntity> findByEmail(String email);

	// Buscar por número de documento (exacto)
	Optional<UsuarioEntity> findByNumeroDocumento(String numeroDocumento);

	// Buscar por teléfono (exacto)
	Optional<UsuarioEntity> findByTelefono(String telefono);

	// Buscar por email y estado activo
	Optional<UsuarioEntity> findByEmailAndEstadoTrue(String email);

	// Buscar por número de documento y estado activo
	Optional<UsuarioEntity> findByNumeroDocumentoAndEstadoTrue(String numeroDocumento);

	// ===== LISTS (búsquedas que pueden retornar múltiples resultados) =====

	// Buscar por apellido paterno (exacto)
	List<UsuarioEntity> findByApellidoPaterno(String apellidoPaterno);

	// Buscar por nombre (exacto)
	List<UsuarioEntity> findByNombre(String nombre);

	// Buscar por apellido paterno ignorando mayúsculas/minúsculas
	List<UsuarioEntity> findByApellidoPaternoIgnoreCase(String apellidoPaterno);

	// Buscar por nombre ignorando mayúsculas/minúsculas
	List<UsuarioEntity> findByNombreIgnoreCase(String nombre);

	// Buscar por apellido paterno que contenga (like)
	List<UsuarioEntity> findByApellidoPaternoContaining(String apellidoPaterno);

	// Buscar por nombre que contenga (like)
	List<UsuarioEntity> findByNombreContaining(String nombre);

	// Buscar por apellido paterno que contenga ignorando mayúsculas/minúsculas
	List<UsuarioEntity> findByApellidoPaternoContainingIgnoreCase(String apellidoPaterno);

	// Buscar por nombre que contenga ignorando mayúsculas/minúsculas
	List<UsuarioEntity> findByNombreContainingIgnoreCase(String nombre);

	// ===== MÉTODOS PERSONALIZADOS CON @Query =====

	// Buscar usuarios por rol y estado activo
	@Query("SELECT u FROM UsuarioEntity u WHERE u.rol.id = :rolId AND u.estado = true")
	List<UsuarioEntity> findByRolAndEstadoTrue(@Param("rolId") Short rolId);

	// Buscar usuarios por tipo de documento y estado activo
	@Query("SELECT u FROM UsuarioEntity u WHERE u.tipoDocumento.id = :tipoDocId AND u.estado = true")
	List<UsuarioEntity> findByTipoDocumentoAndEstadoTrue(@Param("tipoDocId") Short tipoDocId);

	// Booleanos para verificar existencia
	boolean existsByEmail(String email);

	// Verificar existencia por número de documento
	boolean existsByNumeroDocumento(String numeroDocumento);

	// Verificar existencia por email y estado activo
	boolean existsByEmailAndEstadoTrue(String email);

	// Verificar existencia por número de documento y estado activo
	boolean existsByNumeroDocumentoAndEstadoTrue(String numeroDocumento);

	// ===== MÉTODOS DE BÚSQUEDA COMBINADA =====

	// Buscar por nombre y apellido paterno
	List<UsuarioEntity> findByNombreAndApellidoPaterno(String nombre, String apellidoPaterno);

	// Buscar por nombre y apellido paterno ignorando mayúsculas/minúsculas
	List<UsuarioEntity> findByNombreIgnoreCaseAndApellidoPaternoIgnoreCase(String nombre, String apellidoPaterno);

	// Buscar por nombre, apellido paterno y estado activo
	List<UsuarioEntity> findByNombreAndApellidoPaternoAndEstadoTrue(String nombre, String apellidoPaterno);
}