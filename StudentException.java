/**
 * Custom checked exception for business-rule failures
 * (duplicate ID, student not found, etc.).
 */
public class StudentException extends Exception {
    public StudentException(String message) {
        super(message);
    }
}
