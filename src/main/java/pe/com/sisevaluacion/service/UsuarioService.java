package pe.com.sisevaluacion.service;

import java.util.List;
import java.util.Optional;
import pe.com.sisevaluacion.entity.UsuarioEntity;

public interface UsuarioService {
	
    UsuarioEntity crearUsuario(UsuarioEntity usuario);
    
    UsuarioEntity actualizarUsuarioCompleto(Long id, UsuarioEntity usuario);
    
    UsuarioEntity actualizarUsuarioParcial(Long id, UsuarioEntity usuario);
    
    void darDeBajaUsuario(Long id);
    
    void darDeAltaUsuario(Long id);

    void eliminarUsuarioFisicamente(Long id);
    
    List<UsuarioEntity> listarTodosUsuarios();
    
    Optional<UsuarioEntity> buscarUsuarioPorId(Long id);
    
    Optional<UsuarioEntity> buscarUsuarioPorDocumento(String numeroDocumento);
    
    List<UsuarioEntity> buscarUsuariosPorEstado(boolean estado);
    
    List<UsuarioEntity> buscarUsuariosPorRol(String rol);
    
    List<UsuarioEntity> buscarUsuariosPorTipoDocumento(Byte tipoDocumento);
    
    boolean existeUsuarioPorDocumento(String numeroDocumento);
    
    List<UsuarioEntity> buscarUsuariosPorNombre(String nombre);
    
    List<UsuarioEntity> buscarUsuariosPorApellido(String apellidoPaterno);
	
}
