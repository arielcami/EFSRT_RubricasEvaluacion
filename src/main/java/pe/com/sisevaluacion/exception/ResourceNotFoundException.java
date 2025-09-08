package pe.com.sisevaluacion.exception;

@SuppressWarnings("serial")
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
    
    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + " no encontrado con ID: " + id);
    }
    
    public ResourceNotFoundException(String resourceName, String criteria) {
        super(resourceName + " no encontrado con criterio: " + criteria);
    }
}