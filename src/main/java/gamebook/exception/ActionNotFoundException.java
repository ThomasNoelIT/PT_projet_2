package gamebook.exception;

public class ActionNotFoundException extends BaseException {
    public ActionNotFoundException(String message) {
        super(message);
    }

    public ActionNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}