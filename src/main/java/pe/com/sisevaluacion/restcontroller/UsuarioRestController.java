package pe.com.sisevaluacion.restcontroller;

import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.com.sisevaluacion.dto.UsuarioDTO;
import pe.com.sisevaluacion.dto.UsuarioPatchDTO;
import pe.com.sisevaluacion.dto.UsuarioRequestDTO;
import pe.com.sisevaluacion.dto.UsuarioResponseDTO;
import pe.com.sisevaluacion.service.UsuarioService;

@Slf4j
@RestController
@RequestMapping("/api/usuario")
@RequiredArgsConstructor
public class UsuarioRestController {

	private final UsuarioService usuarioService;

	// GET - Obtener todos los usuarios
	@GetMapping
	public ResponseEntity<List<UsuarioDTO>> getAllUsuarios() {
		log.info("Obteniendo todos los usuarios");
		List<UsuarioDTO> usuarios = usuarioService.findAll();
		return ResponseEntity.ok(usuarios);
	}

	// GET - Obtener usuario por ID
	@GetMapping("/{id}")
	public ResponseEntity<UsuarioDTO> getUsuarioById(@PathVariable Integer id) {
		log.info("Obteniendo usuario por ID: {}", id);
		Optional<UsuarioDTO> usuario = usuarioService.findById(id);
		return usuario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// GET - Obtener usuario por email
	@GetMapping("/email/{email}")
	public ResponseEntity<UsuarioDTO> getUsuarioByEmail(@PathVariable String email) {
		log.info("Obteniendo usuario por email: {}", email);
		Optional<UsuarioDTO> usuario = usuarioService.findByEmail(email);
		return usuario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// GET - Obtener usuario por número de documento
	@GetMapping("/documento/{numeroDocumento}")
	public ResponseEntity<UsuarioDTO> getUsuarioByNumeroDocumento(@PathVariable String numeroDocumento) {
		log.info("Obteniendo usuario por número de documento: {}", numeroDocumento);
		Optional<UsuarioDTO> usuario = usuarioService.findByNumeroDocumento(numeroDocumento);
		return usuario.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}

	// GET - Obtener usuarios activos
	@GetMapping("/activos")
	public ResponseEntity<List<UsuarioDTO>> getUsuariosActivos() {
		log.info("Obteniendo usuarios activos");
		List<UsuarioDTO> usuarios = usuarioService.findAllActive();
		return ResponseEntity.ok(usuarios);
	}

	// GET - Obtener usuarios inactivos
	@GetMapping("/inactivos")
	public ResponseEntity<List<UsuarioDTO>> getUsuariosInactivos() {
		log.info("Obteniendo usuarios inactivos");
		List<UsuarioDTO> usuarios = usuarioService.findAllInactive();
		return ResponseEntity.ok(usuarios);
	}

	// GET - Buscar usuarios por nombre
	@GetMapping("/buscar/nombre/{nombre}")
	public ResponseEntity<List<UsuarioDTO>> getUsuariosByNombre(@PathVariable String nombre) {
		log.info("Buscando usuarios por nombre: {}", nombre);
		List<UsuarioDTO> usuarios = usuarioService.findByNombre(nombre);
		return ResponseEntity.ok(usuarios);
	}

	// GET - Buscar usuarios por apellido paterno
	@GetMapping("/buscar/apellido/{apellidoPaterno}")
	public ResponseEntity<List<UsuarioDTO>> getUsuariosByApellidoPaterno(@PathVariable String apellidoPaterno) {
		log.info("Buscando usuarios por apellido paterno: {}", apellidoPaterno);
		List<UsuarioDTO> usuarios = usuarioService.findByApellidoPaterno(apellidoPaterno);
		return ResponseEntity.ok(usuarios);
	}

	// GET - Buscar usuarios por nombre que contenga
	@GetMapping("/buscar/nombre/contiene/{nombre}")
	public ResponseEntity<List<UsuarioDTO>> getUsuariosByNombreContaining(@PathVariable String nombre) {
		log.info("Buscando usuarios por nombre que contenga: {}", nombre);
		List<UsuarioDTO> usuarios = usuarioService.findByNombreContaining(nombre);
		return ResponseEntity.ok(usuarios);
	}

	// GET - Buscar usuarios por nombre y apellido
	@GetMapping("/buscar/nombre/{nombre}/apellido/{apellidoPaterno}")
	public ResponseEntity<List<UsuarioDTO>> getUsuariosByNombreAndApellido(@PathVariable String nombre,
			@PathVariable String apellidoPaterno) {
		log.info("Buscando usuarios por nombre: {} y apellido: {}", nombre, apellidoPaterno);
		List<UsuarioDTO> usuarios = usuarioService.findByNombreAndApellidoPaterno(nombre, apellidoPaterno);
		return ResponseEntity.ok(usuarios);
	}

	// POST - Crear nuevo usuario
	@PostMapping
	public ResponseEntity<UsuarioResponseDTO> createUsuario(@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
		log.info("Creando nuevo usuario: {}", usuarioRequestDTO.getEmail());
		try {
			UsuarioResponseDTO response = usuarioService.create(usuarioRequestDTO);
			return ResponseEntity.status(HttpStatus.CREATED).body(response);
		} catch (RuntimeException e) {
			log.error("Error al crear usuario: {}", e.getMessage());
			return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
		}
	}

	// PUT - Actualizar usuario existente
	@PutMapping("/{id}")
	public ResponseEntity<UsuarioResponseDTO> updateUsuario(@PathVariable Integer id,
			@Valid @RequestBody UsuarioRequestDTO usuarioRequestDTO) {
		log.info("Actualizando usuario con ID: {}", id);
		try {
			UsuarioResponseDTO response = usuarioService.update(id, usuarioRequestDTO);
			return ResponseEntity.ok(response);
		} catch (RuntimeException e) {
			log.error("Error al actualizar usuario: {}", e.getMessage());
			return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
		}
	}

	// DELETE - Eliminar usuario permanentemente
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteUsuario(@PathVariable Integer id) {
		log.info("Eliminando usuario con ID: {}", id);
		try {
			usuarioService.delete(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			log.error("Error al eliminar usuario: {}", e.getMessage());
			return ResponseEntity.notFound().build();
		}
	}

	// PATCH - Activar usuario
	@PatchMapping("/{id}/activar")
	public ResponseEntity<Void> activateUsuario(@PathVariable Integer id) {
		log.info("Activando usuario con ID: {}", id);
		try {
			usuarioService.activate(id);
			return ResponseEntity.ok().build();
		} catch (RuntimeException e) {
			log.error("Error al activar usuario: {}", e.getMessage());
			return ResponseEntity.notFound().build();
		}
	}

	// PATCH - Desactivar usuario
	@PatchMapping("/{id}/desactivar")
	public ResponseEntity<Void> deactivateUsuario(@PathVariable Integer id) {
		log.info("Desactivando usuario con ID: {}", id);
		try {
			usuarioService.deactivate(id);
			return ResponseEntity.ok().build();
		} catch (RuntimeException e) {
			log.error("Error al desactivar usuario: {}", e.getMessage());
			return ResponseEntity.notFound().build();
		}
	}
	
	// PATCH - Actualización parcial de usuario
	@PatchMapping("/{id}")
	public ResponseEntity<UsuarioResponseDTO> partialUpdateUsuario(@PathVariable Integer id, @Valid @RequestBody UsuarioPatchDTO usuarioPatchDTO) {
	    log.info("Actualización parcial del usuario con ID: {}", id);
	    try {
	        UsuarioResponseDTO response = usuarioService.partialUpdate(id, usuarioPatchDTO);
	        return ResponseEntity.ok(response);
	    } catch (RuntimeException e) {
	        log.error("Error en actualización parcial del usuario: {}", e.getMessage());
	        return ResponseEntity.badRequest().body(createErrorResponse(e.getMessage()));
	    }
	}

	// Método auxiliar para crear respuestas de error
	private UsuarioResponseDTO createErrorResponse(String mensaje) {
		UsuarioResponseDTO response = new UsuarioResponseDTO();
		response.setMensaje(mensaje);
		return response;
	}
}