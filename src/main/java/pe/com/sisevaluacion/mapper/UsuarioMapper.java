package pe.com.sisevaluacion.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import pe.com.sisevaluacion.dto.UsuarioDTO;
import pe.com.sisevaluacion.dto.UsuarioRequestDTO;
import pe.com.sisevaluacion.dto.UsuarioResponseDTO;
import pe.com.sisevaluacion.entity.RolEntity;
import pe.com.sisevaluacion.entity.TipoDocumentoEntity;
import pe.com.sisevaluacion.entity.base.UsuarioEntity;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

	// Entity -> DTO (para consultas)
	@Mapping(target = "tipoDocumento", source = "tipoDocumento.nombre")
	@Mapping(target = "rol", source = "rol.nombre")
	UsuarioDTO usuarioToUsuarioDTO(UsuarioEntity usuarioEntity);

	// RequestDTO -> Entity (para crear)
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "estado", ignore = true)
	@Mapping(target = "creadoEn", ignore = true)
	@Mapping(target = "actualizadoEn", ignore = true)
	@Mapping(target = "tipoDocumento", source = "tipoDocumentoId", qualifiedByName = "idToTipoDocumento")
	@Mapping(target = "rol", source = "rolId", qualifiedByName = "idToRol")
	UsuarioEntity usuarioRequestToUsuarioEntity(UsuarioRequestDTO usuarioRequestDTO);

	// Entity -> ResponseDTO (para respuestas de creación/actualización)
	@Mapping(target = "tipoDocumento", source = "tipoDocumento.nombre")
	@Mapping(target = "rol", source = "rol.nombre")
	@Mapping(target = "mensaje", ignore = true) // Se setea manualmente en el service
	UsuarioResponseDTO usuarioToUsuarioResponseDTO(UsuarioEntity usuarioEntity);

	// Actualizar Entity existente con datos del RequestDTO
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "estado", ignore = true)
	@Mapping(target = "creadoEn", ignore = true)
	@Mapping(target = "actualizadoEn", ignore = true)
	@Mapping(target = "tipoDocumento", source = "tipoDocumentoId", qualifiedByName = "idToTipoDocumento")
	@Mapping(target = "rol", source = "rolId", qualifiedByName = "idToRol")
	void updateUsuarioFromRequest(@MappingTarget UsuarioEntity usuarioEntity, UsuarioRequestDTO usuarioRequestDTO);

	// Métodos helpers para conversiones de IDs a Entidades
	@Named("idToTipoDocumento")
	default TipoDocumentoEntity idToTipoDocumento(Short id) {
		if (id == null)
			return null;
		TipoDocumentoEntity tipoDoc = new TipoDocumentoEntity();
		tipoDoc.setId(id);
		return tipoDoc;
	}

	@Named("idToRol")
	default RolEntity idToRol(Short id) {
		if (id == null)
			return null;
		RolEntity rol = new RolEntity();
		rol.setId(id);
		return rol;
	}
}