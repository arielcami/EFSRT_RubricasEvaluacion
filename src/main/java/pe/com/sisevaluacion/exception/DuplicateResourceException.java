package pe.com.sisevaluacion.exception;

@SuppressWarnings("serial")
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
    
    public DuplicateResourceException(String resourceName, String field, String value) {
        super(resourceName + " ya existe con " + field + ": " + value);
    }
}