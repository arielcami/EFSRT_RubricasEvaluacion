package pe.com.sisevaluacion.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import pe.com.sisevaluacion.dto.UsuarioDTO;
import pe.com.sisevaluacion.dto.UsuarioPatchDTO;
import pe.com.sisevaluacion.dto.UsuarioRequestDTO;
import pe.com.sisevaluacion.dto.UsuarioResponseDTO;
import pe.com.sisevaluacion.entity.RolEntity;
import pe.com.sisevaluacion.entity.TipoDocumentoEntity;
import pe.com.sisevaluacion.entity.base.UsuarioEntity;
import pe.com.sisevaluacion.mapper.UsuarioMapper;
import pe.com.sisevaluacion.repository.UsuarioRepository;
import pe.com.sisevaluacion.service.UsuarioService;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

	private final UsuarioRepository usuarioRepository;
	private final UsuarioMapper usuarioMapper;
	private final PasswordEncoder passwordEncoder;

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findAll() {
		log.info("Buscando todos los usuarios");
		return usuarioRepository.findAll().stream().map(usuarioMapper::usuarioToUsuarioDTO)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<UsuarioDTO> findById(Integer id) {
		log.info("Buscando usuario por ID: {}", id);
		return usuarioRepository.findById(id).map(usuarioMapper::usuarioToUsuarioDTO);
	}

	@Override
	@Transactional
	public UsuarioResponseDTO create(UsuarioRequestDTO usuarioRequestDTO) {
		log.info("Creando nuevo usuario: {}", usuarioRequestDTO.getEmail());

		// Validar que el email no exista
		if (usuarioRepository.existsByEmail(usuarioRequestDTO.getEmail())) {
			throw new RuntimeException("El email ya está registrado");
		}

		// Validar que el número de documento no exista
		if (usuarioRepository.existsByNumeroDocumento(usuarioRequestDTO.getNumeroDocumento())) {
			throw new RuntimeException("El número de documento ya está registrado");
		}

		// Mapear DTO a Entity
		UsuarioEntity usuarioEntity = usuarioMapper.usuarioRequestToUsuarioEntity(usuarioRequestDTO);

		// Cifrar password
		usuarioEntity.setPassword(passwordEncoder.encode(usuarioRequestDTO.getPassword()));

		// Establecer estado activo por defecto
		usuarioEntity.setEstado(true);

		// Guardar en base de datos
		UsuarioEntity usuarioGuardado = usuarioRepository.save(usuarioEntity);

		UsuarioEntity usuarioCompleto = usuarioRepository.findById(usuarioGuardado.getId())
				.orElseThrow(() -> new RuntimeException("Error al recuperar usuario creado"));

		// Crear respuesta con la entidad completa
		UsuarioResponseDTO response = usuarioMapper.usuarioToUsuarioResponseDTO(usuarioCompleto);
		response.setMensaje("Usuario creado exitosamente");

		log.info("Usuario creado con ID: {}", usuarioGuardado.getId());
		return response;
	}

	@Override
	@Transactional
	public UsuarioResponseDTO update(Integer id, UsuarioRequestDTO usuarioRequestDTO) {
		log.info("Actualizando usuario con ID: {}", id);

		// Buscar usuario existente
		UsuarioEntity usuarioExistente = usuarioRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

		// Validar email único (si cambió)
		if (!usuarioExistente.getEmail().equals(usuarioRequestDTO.getEmail())
				&& usuarioRepository.existsByEmail(usuarioRequestDTO.getEmail())) {
			throw new RuntimeException("El email ya está registrado");
		}

		// Validar número de documento único (si cambió)
		if (!usuarioExistente.getNumeroDocumento().equals(usuarioRequestDTO.getNumeroDocumento())
				&& usuarioRepository.existsByNumeroDocumento(usuarioRequestDTO.getNumeroDocumento())) {
			throw new RuntimeException("El número de documento ya está registrado");
		}

		// Actualizar entity con datos del DTO
		usuarioMapper.updateUsuarioFromRequest(usuarioExistente, usuarioRequestDTO);

		// Cifrar nueva password si se proporcionó
		if (usuarioRequestDTO.getPassword() != null && !usuarioRequestDTO.getPassword().trim().isEmpty()) {
			usuarioExistente.setPassword(passwordEncoder.encode(usuarioRequestDTO.getPassword()));
		}

		// Guardar cambios
		UsuarioEntity usuarioActualizado = usuarioRepository.save(usuarioExistente);

		UsuarioEntity usuarioCompleto = usuarioRepository.findById(usuarioActualizado.getId())
				.orElseThrow(() -> new RuntimeException("Error al recuperar usuario actualizado"));

		// Crear respuesta
		UsuarioResponseDTO response = usuarioMapper.usuarioToUsuarioResponseDTO(usuarioCompleto);
		response.setMensaje("Usuario actualizado exitosamente");

		log.info("Usuario actualizado con ID: {}", id);
		return response;
	}

	@Override
	@Transactional
	public void delete(Integer id) {
		log.info("Eliminando usuario con ID: {}", id);

		UsuarioEntity usuario = usuarioRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

		usuarioRepository.delete(usuario);
		log.info("Usuario eliminado con ID: {}", id);
	}

	@Override
	@Transactional
	public void activate(Integer id) {
		log.info("Activando usuario con ID: {}", id);

		UsuarioEntity usuario = usuarioRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

		usuario.setEstado(true);
		usuarioRepository.save(usuario);
		log.info("Usuario activado con ID: {}", id);
	}

	@Override
	@Transactional
	public void deactivate(Integer id) {
		log.info("Desactivando usuario con ID: {}", id);

		UsuarioEntity usuario = usuarioRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

		usuario.setEstado(false);
		usuarioRepository.save(usuario);
		log.info("Usuario desactivado con ID: {}", id);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findAllActive() {
		log.info("Buscando usuarios activos");
		return usuarioRepository.findByEstadoTrue().stream().map(usuarioMapper::usuarioToUsuarioDTO)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findAllInactive() {
		log.info("Buscando usuarios inactivos");
		return usuarioRepository.findByEstadoFalse().stream().map(usuarioMapper::usuarioToUsuarioDTO)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<UsuarioDTO> findByEmail(String email) {
		log.info("Buscando usuario por email: {}", email);
		return usuarioRepository.findByEmail(email).map(usuarioMapper::usuarioToUsuarioDTO);
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<UsuarioDTO> findByNumeroDocumento(String numeroDocumento) {
		log.info("Buscando usuario por número de documento: {}", numeroDocumento);
		return usuarioRepository.findByNumeroDocumento(numeroDocumento).map(usuarioMapper::usuarioToUsuarioDTO);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findByNombre(String nombre) {
		log.info("Buscando usuarios por nombre: {}", nombre);
		return usuarioRepository.findByNombre(nombre).stream().map(usuarioMapper::usuarioToUsuarioDTO)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findByApellidoPaterno(String apellidoPaterno) {
		log.info("Buscando usuarios por apellido paterno: {}", apellidoPaterno);
		return usuarioRepository.findByApellidoPaterno(apellidoPaterno).stream().map(usuarioMapper::usuarioToUsuarioDTO)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findByNombreContaining(String nombre) {
		log.info("Buscando usuarios por nombre que contenga: {}", nombre);
		return usuarioRepository.findByNombreContaining(nombre).stream().map(usuarioMapper::usuarioToUsuarioDTO)
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findByApellidoPaternoContaining(String apellidoPaterno) {
		log.info("Buscando usuarios por apellido paterno que contenga: {}", apellidoPaterno);
		return usuarioRepository.findByApellidoPaternoContaining(apellidoPaterno).stream()
				.map(usuarioMapper::usuarioToUsuarioDTO).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsByEmail(String email) {
		return usuarioRepository.existsByEmail(email);
	}

	@Override
	@Transactional(readOnly = true)
	public boolean existsByNumeroDocumento(String numeroDocumento) {
		return usuarioRepository.existsByNumeroDocumento(numeroDocumento);
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findByNombreAndApellidoPaterno(String nombre, String apellidoPaterno) {
		log.info("Buscando usuarios por nombre: {} y apellido paterno: {}", nombre, apellidoPaterno);
		return usuarioRepository.findByNombreAndApellidoPaterno(nombre, apellidoPaterno).stream()
				.map(usuarioMapper::usuarioToUsuarioDTO).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findByRol(String rolNombre) {
		log.info("Buscando usuarios por rol: {}", rolNombre);
		// Este método requeriría una consulta más compleja o un join
		// Por ahora retornamos todos y filtramos por nombre de rol
		return usuarioRepository.findAll().stream()
				.filter(usuario -> usuario.getRol() != null && rolNombre.equals(usuario.getRol().getNombre()))
				.map(usuarioMapper::usuarioToUsuarioDTO).collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	public List<UsuarioDTO> findByTipoDocumento(String tipoDocumentoNombre) {
		log.info("Buscando usuarios por tipo de documento: {}", tipoDocumentoNombre);
		// Similar al método anterior, filtramos por nombre de tipo documento
		return usuarioRepository.findAll().stream()
				.filter(usuario -> usuario.getTipoDocumento() != null
						&& tipoDocumentoNombre.equals(usuario.getTipoDocumento().getNombre()))
				.map(usuarioMapper::usuarioToUsuarioDTO).collect(Collectors.toList());
	}

	@Override
	@Transactional
	public UsuarioResponseDTO partialUpdate(Integer id, UsuarioPatchDTO usuarioPatchDTO) {
		log.info("Actualización parcial del usuario con ID: {}", id);

		// Buscar usuario existente
		UsuarioEntity usuarioExistente = usuarioRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + id));

		// Actualizar solo los campos que no son null en el DTO
		if (usuarioPatchDTO.getSexo() != null) {
			usuarioExistente.setSexo(usuarioPatchDTO.getSexo());
		}

		if (usuarioPatchDTO.getNombre() != null) {
			usuarioExistente.setNombre(usuarioPatchDTO.getNombre());
		}

		if (usuarioPatchDTO.getSegundoNombre() != null) {
			usuarioExistente.setSegundoNombre(usuarioPatchDTO.getSegundoNombre());
		}

		if (usuarioPatchDTO.getApellidoPaterno() != null) {
			usuarioExistente.setApellidoPaterno(usuarioPatchDTO.getApellidoPaterno());
		}

		if (usuarioPatchDTO.getApellidoMaterno() != null) {
			usuarioExistente.setApellidoMaterno(usuarioPatchDTO.getApellidoMaterno());
		}

		if (usuarioPatchDTO.getTelefono() != null) {
			usuarioExistente.setTelefono(usuarioPatchDTO.getTelefono());
		}

		if (usuarioPatchDTO.getEmail() != null) {
			// Validar email único si cambió
			if (!usuarioExistente.getEmail().equals(usuarioPatchDTO.getEmail())
					&& usuarioRepository.existsByEmail(usuarioPatchDTO.getEmail())) {
				throw new RuntimeException("El email ya está registrado");
			}
			usuarioExistente.setEmail(usuarioPatchDTO.getEmail());
		}

		if (usuarioPatchDTO.getPassword() != null && !usuarioPatchDTO.getPassword().trim().isEmpty()) {
			usuarioExistente.setPassword(passwordEncoder.encode(usuarioPatchDTO.getPassword()));
		}

		if (usuarioPatchDTO.getTipoDocumentoId() != null) {
			TipoDocumentoEntity tipoDoc = new TipoDocumentoEntity();
			tipoDoc.setId(usuarioPatchDTO.getTipoDocumentoId());
			usuarioExistente.setTipoDocumento(tipoDoc);
		}

		if (usuarioPatchDTO.getRolId() != null) {
			RolEntity rol = new RolEntity();
			rol.setId(usuarioPatchDTO.getRolId());
			usuarioExistente.setRol(rol);
		}

		if (usuarioPatchDTO.getEstado() != null) {
			usuarioExistente.setEstado(usuarioPatchDTO.getEstado());
		}

		// Guardar cambios
		UsuarioEntity usuarioActualizado = usuarioRepository.save(usuarioExistente);

		// Recargar la entidad con las relaciones completas
		UsuarioEntity usuarioCompleto = usuarioRepository.findById(usuarioActualizado.getId())
				.orElseThrow(() -> new RuntimeException("Error al recuperar usuario actualizado"));

		// Crear respuesta
		UsuarioResponseDTO response = usuarioMapper.usuarioToUsuarioResponseDTO(usuarioCompleto);
		response.setMensaje("Usuario actualizado exitosamente");

		log.info("Usuario actualizado con ID: {}", id);
		return response;
	}
}