package pe.com.sisevaluacion.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pe.com.sisevaluacion.entity.UsuarioEntity;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

	Optional<UsuarioEntity> findByNumeroDocumento(String numeroDocumento);

	List<UsuarioEntity> findByEstado(boolean estado);

	List<UsuarioEntity> findByRol(String rol);

	Optional<UsuarioEntity> findByNumeroDocumentoIgnoreCase(String numeroDocumento);

	boolean existsByNumeroDocumento(String numeroDocumento);

	@Modifying
	@Query("UPDATE UsuarioEntity u SET u.estado = false WHERE u.id = :id")
	void darDeBaja(@Param("id") Long id);

	@Modifying
	@Query("UPDATE UsuarioEntity u SET u.estado = true WHERE u.id = :id")
	void darDeAlta(@Param("id") Long id);

	@Modifying
	@Query("DELETE FROM UsuarioEntity u WHERE u.id = :id")
	void eliminarFisicamente(@Param("id") Long id);

	List<UsuarioEntity> findByTipoDocumento(Byte tipoDocumento);

	List<UsuarioEntity> findByApellidoPaterno(String apellidoPaterno);

	List<UsuarioEntity> findByNombreContainingIgnoreCase(String nombre);

	List<UsuarioEntity> findByNombreAndApellidoPaterno(String nombre, String apellidoPaterno);
}