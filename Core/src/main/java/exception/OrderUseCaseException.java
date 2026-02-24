package exception;

public class OrderUseCaseException extends RuntimeException {
    public OrderUseCaseException(String message) {
        super(message);
    }
}
