package exception;

public class UserUseCaseException extends RuntimeException {
    public UserUseCaseException(String message) {
        super(message);
    }
}
