package pe.com.sisevaluacion.service.impl;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import pe.com.sisevaluacion.entity.UsuarioEntity;
import pe.com.sisevaluacion.exception.DuplicateResourceException;
import pe.com.sisevaluacion.exception.ResourceNotFoundException;
import pe.com.sisevaluacion.repository.UsuarioRepository;
import pe.com.sisevaluacion.service.UsuarioService;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

	private final UsuarioRepository usuarioRepository;

	@Override
	@Transactional
	public UsuarioEntity crearUsuario(UsuarioEntity usuario) {
		if (usuarioRepository.existsByNumeroDocumento(usuario.getNumeroDocumento())) {
			throw new DuplicateResourceException("Usuario", "número de documento", usuario.getNumeroDocumento());
		}

		usuario.setEstado(true);
		return usuarioRepository.save(usuario);
	}

	@Override
	@Transactional
	public UsuarioEntity actualizarUsuarioCompleto(Long id, UsuarioEntity usuario) {
		return usuarioRepository.findById(id).map(usuarioExistente -> {
			if (!usuarioExistente.getNumeroDocumento().equals(usuario.getNumeroDocumento())
					&& usuarioRepository.existsByNumeroDocumento(usuario.getNumeroDocumento())) {
				throw new DuplicateResourceException("Usuario", "número de documento", usuario.getNumeroDocumento());
			}

			usuarioExistente.setNombre(usuario.getNombre());
			usuarioExistente.setSegundoNombre(usuario.getSegundoNombre());
			usuarioExistente.setApellidoPaterno(usuario.getApellidoPaterno());
			usuarioExistente.setApellidoMaterno(usuario.getApellidoMaterno());
			usuarioExistente.setTipoDocumento(usuario.getTipoDocumento());
			usuarioExistente.setNumeroDocumento(usuario.getNumeroDocumento());
			usuarioExistente.setRol(usuario.getRol());
			usuarioExistente.setEstado(usuario.isEstado());

			return usuarioRepository.save(usuarioExistente);
		}).orElseThrow(() -> new ResourceNotFoundException("Usuario", id));
	}

	@Override
	@Transactional
	public UsuarioEntity actualizarUsuarioParcial(Long id, UsuarioEntity usuario) {
		return usuarioRepository.findById(id).map(usuarioExistente -> {
			if (usuario.getNombre() != null) {
				usuarioExistente.setNombre(usuario.getNombre());
			}
			if (usuario.getSegundoNombre() != null) {
				usuarioExistente.setSegundoNombre(usuario.getSegundoNombre());
			}
			if (usuario.getApellidoPaterno() != null) {
				usuarioExistente.setApellidoPaterno(usuario.getApellidoPaterno());
			}
			if (usuario.getApellidoMaterno() != null) {
				usuarioExistente.setApellidoMaterno(usuario.getApellidoMaterno());
			}
			if (usuario.getTipoDocumento() != null) {
				usuarioExistente.setTipoDocumento(usuario.getTipoDocumento());
			}
			if (usuario.getNumeroDocumento() != null
					&& !usuarioExistente.getNumeroDocumento().equals(usuario.getNumeroDocumento())) {
				if (usuarioRepository.existsByNumeroDocumento(usuario.getNumeroDocumento())) {
					throw new DuplicateResourceException("Usuario", "número de documento",
							usuario.getNumeroDocumento());
				}
				usuarioExistente.setNumeroDocumento(usuario.getNumeroDocumento());
			}
			if (usuario.getRol() != null) {
				usuarioExistente.setRol(usuario.getRol());
			}
			usuarioExistente.setEstado(usuario.isEstado());

			return usuarioRepository.save(usuarioExistente);
		}).orElseThrow(() -> new ResourceNotFoundException("Usuario", id));
	}

	@Override
	@Transactional
	public void darDeBajaUsuario(Long id) {
		if (!usuarioRepository.existsById(id)) {
			throw new ResourceNotFoundException("Usuario", id);
		}
		usuarioRepository.darDeBaja(id);
	}

	@Override
	@Transactional
	public void darDeAltaUsuario(Long id) {
		if (!usuarioRepository.existsById(id)) {
			throw new ResourceNotFoundException("Usuario", id);
		}
		usuarioRepository.darDeAlta(id);
	}

	@Override
	@Transactional
	public void eliminarUsuarioFisicamente(Long id) {
		if (!usuarioRepository.existsById(id)) {
			throw new ResourceNotFoundException("Usuario", id);
		}
		usuarioRepository.eliminarFisicamente(id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioEntity> listarTodosUsuarios() {
		return usuarioRepository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<UsuarioEntity> buscarUsuarioPorId(Long id) {
		return usuarioRepository.findById(id);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<UsuarioEntity> buscarUsuarioPorDocumento(String numeroDocumento) {
		return usuarioRepository.findByNumeroDocumento(numeroDocumento);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioEntity> buscarUsuariosPorEstado(boolean estado) {
		return usuarioRepository.findByEstado(estado);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioEntity> buscarUsuariosPorRol(String rol) {
		return usuarioRepository.findByRol(rol);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioEntity> buscarUsuariosPorTipoDocumento(Byte tipoDocumento) {
		return usuarioRepository.findByTipoDocumento(tipoDocumento);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existeUsuarioPorDocumento(String numeroDocumento) {
		return usuarioRepository.existsByNumeroDocumento(numeroDocumento);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioEntity> buscarUsuariosPorNombre(String nombre) {
		return usuarioRepository.findByNombreContainingIgnoreCase(nombre);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioEntity> buscarUsuariosPorApellido(String apellidoPaterno) {
		return usuarioRepository.findByApellidoPaterno(apellidoPaterno);
	}
}