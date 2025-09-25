package pe.com.sisevaluacion.service;

import java.util.List;
import java.util.Optional;
import pe.com.sisevaluacion.dto.UsuarioDTO;
import pe.com.sisevaluacion.dto.UsuarioPatchDTO;
import pe.com.sisevaluacion.dto.UsuarioRequestDTO;
import pe.com.sisevaluacion.dto.UsuarioResponseDTO;

public interface UsuarioService {

	// Operaciones CRUD básicas
	List<UsuarioDTO> findAll();
	Optional<UsuarioDTO> findById(Integer id);
	UsuarioResponseDTO create(UsuarioRequestDTO usuarioRequestDTO);
	UsuarioResponseDTO update(Integer id, UsuarioRequestDTO usuarioRequestDTO);
	void delete(Integer id);
	UsuarioResponseDTO partialUpdate(Integer id, UsuarioPatchDTO usuarioPatchDTO);

	// Operaciones de estado
	void activate(Integer id);
	void deactivate(Integer id);
	List<UsuarioDTO> findAllActive();
	List<UsuarioDTO> findAllInactive();

	// Búsquedas específicas
	Optional<UsuarioDTO> findByEmail(String email);

	Optional<UsuarioDTO> findByNumeroDocumento(String numeroDocumento);
	List<UsuarioDTO> findByNombre(String nombre);
	List<UsuarioDTO> findByApellidoPaterno(String apellidoPaterno);
	List<UsuarioDTO> findByNombreContaining(String nombre);
	List<UsuarioDTO> findByApellidoPaternoContaining(String apellidoPaterno);

	// Validaciones de existencia
	boolean existsByEmail(String email);
	boolean existsByNumeroDocumento(String numeroDocumento);
	
	// Búsquedas combinadas
	List<UsuarioDTO> findByNombreAndApellidoPaterno(String nombre, String apellidoPaterno);
	List<UsuarioDTO> findByRol(String rolNombre);
	List<UsuarioDTO> findByTipoDocumento(String tipoDocumentoNombre);
}