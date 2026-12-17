package exception;

public class InvalidDriverDataException extends RuntimeException {
    public InvalidDriverDataException (String massage) {
        super(massage);
    }
}
