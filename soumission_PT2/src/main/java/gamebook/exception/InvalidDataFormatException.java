package gamebook.exception;

public class InvalidDataFormatException extends BaseException {
    public InvalidDataFormatException(String message) {
        super(message);
    }

    public InvalidDataFormatException(String message, Throwable cause) {
        super(message, cause);
    }
}