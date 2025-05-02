
package gamebook.exception;

/**
 * A base class for custom exceptions within the application. This class extends
 * the {@code Exception} class and provides constructors for defining custom
 * exception messages and causes.
 *
 * <p>Subclasses can be created by extending this base exception to provide
 * specific exception types for various error scenarios.
 */
public class BaseException extends Exception {
    public BaseException(String message) {
        super(message);
    }

    public BaseException(String message, Throwable cause) {
        super(message, cause);
    }
}