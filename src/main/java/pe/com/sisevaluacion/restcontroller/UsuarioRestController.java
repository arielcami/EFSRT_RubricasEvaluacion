package pe.com.sisevaluacion.restcontroller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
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
import pe.com.sisevaluacion.entity.UsuarioEntity;
import pe.com.sisevaluacion.service.UsuarioService;

@RestController
@RequestMapping("/api/usuario")
public class UsuarioRestController {

	@Autowired
	private UsuarioService service;

	@PostMapping
	public ResponseEntity<UsuarioEntity> crearUsuario(@RequestBody UsuarioEntity usuario) {
		UsuarioEntity nuevoUsuario = service.crearUsuario(usuario);
		return new ResponseEntity<>(nuevoUsuario, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<UsuarioEntity> actualizarUsuarioCompleto(@PathVariable Long id,
			@RequestBody UsuarioEntity usuario) {
		UsuarioEntity usuarioActualizado = service.actualizarUsuarioCompleto(id, usuario);
		return new ResponseEntity<>(usuarioActualizado, HttpStatus.OK);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<UsuarioEntity> actualizarUsuarioParcial(@PathVariable Long id,
			@RequestBody UsuarioEntity usuario) {
		UsuarioEntity usuarioActualizado = service.actualizarUsuarioParcial(id, usuario);
		return new ResponseEntity<>(usuarioActualizado, HttpStatus.OK);
	}

	@PatchMapping("/{id}/baja")
	public ResponseEntity<Void> darDeBajaUsuario(@PathVariable Long id) {
		service.darDeBajaUsuario(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PatchMapping("/{id}/alta")
	public ResponseEntity<Void> darDeAltaUsuario(@PathVariable Long id) {
		service.darDeAltaUsuario(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarUsuarioFisicamente(@PathVariable Long id) {
		service.eliminarUsuarioFisicamente(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}

	@GetMapping
	public ResponseEntity<List<UsuarioEntity>> listarTodosUsuarios() {
		List<UsuarioEntity> usuarios = service.listarTodosUsuarios();
		return new ResponseEntity<>(usuarios, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<UsuarioEntity> buscarUsuarioPorId(@PathVariable Long id) {
		Optional<UsuarioEntity> usuario = service.buscarUsuarioPorId(id);
		return usuario.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
				.orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}

	@GetMapping("/documento/{numeroDocumento}")
	public ResponseEntity<UsuarioEntity> buscarUsuarioPorDocumento(@PathVariable String numeroDocumento) {
		Optional<UsuarioEntity> usuario = service.buscarUsuarioPorDocumento(numeroDocumento);
		return usuario.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
				.orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}

	@GetMapping("/estado/{estado}")
	public ResponseEntity<List<UsuarioEntity>> buscarUsuariosPorEstado(@PathVariable boolean estado) {
		List<UsuarioEntity> usuarios = service.buscarUsuariosPorEstado(estado);
		return new ResponseEntity<>(usuarios, HttpStatus.OK);
	}

	@GetMapping("/rol/{rol}")
	public ResponseEntity<List<UsuarioEntity>> buscarUsuariosPorRol(@PathVariable String rol) {
		List<UsuarioEntity> usuarios = service.buscarUsuariosPorRol(rol);
		return new ResponseEntity<>(usuarios, HttpStatus.OK);
	}

	@GetMapping("/tipo-documento/{tipoDocumento}")
	public ResponseEntity<List<UsuarioEntity>> buscarUsuariosPorTipoDocumento(@PathVariable Byte tipoDocumento) {
		List<UsuarioEntity> usuarios = service.buscarUsuariosPorTipoDocumento(tipoDocumento);
		return new ResponseEntity<>(usuarios, HttpStatus.OK);
	}

	@GetMapping("/existe-documento/{numeroDocumento}")
	public ResponseEntity<Boolean> existeUsuarioPorDocumento(@PathVariable String numeroDocumento) {
		boolean existe = service.existeUsuarioPorDocumento(numeroDocumento);
		return new ResponseEntity<>(existe, HttpStatus.OK);
	}

	@GetMapping("/nombre/{nombre}")
	public ResponseEntity<List<UsuarioEntity>> buscarUsuariosPorNombre(@PathVariable String nombre) {
		List<UsuarioEntity> usuarios = service.buscarUsuariosPorNombre(nombre);
		return new ResponseEntity<>(usuarios, HttpStatus.OK);
	}

	@GetMapping("/apellido/{apellidoPaterno}")
	public ResponseEntity<List<UsuarioEntity>> buscarUsuariosPorApellido(@PathVariable String apellidoPaterno) {
		List<UsuarioEntity> usuarios = service.buscarUsuariosPorApellido(apellidoPaterno);
		return new ResponseEntity<>(usuarios, HttpStatus.OK);
	}
}