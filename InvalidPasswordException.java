public class InvalidPasswordException extends RuntimeException {
    /**
     * Constructor for creating an InvalidPasswordException object with a custom error message.
     * @param error The error message indicating the reason for the exception.
     */
    public InvalidPasswordException(String error) {
        super(error);
    }
}
