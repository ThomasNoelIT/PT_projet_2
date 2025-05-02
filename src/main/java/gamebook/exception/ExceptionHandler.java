package gamebook.exception;

/**
 * ExceptionHandler is a utility class that provides a method to handle
 * various types of exceptions and outputs appropriate error messages
 * based on the exception type.
 *
 * Supported exceptions include:
 * - InvalidCommandException
 * - NodeNotFoundException
 * - InvalidDataFormatException
 * - ValidationException
 * - BaseException
 * - RuntimeException
 * - NumberFormatException
 * - NullPointerException
 *
 * For custom exceptions extending from BaseException, this class provides
 * specific messages to improve debugging and error handling for the application.
 * If an exception type is not explicitly handled, it defaults to a generic error message.
 */
public class ExceptionHandler {

    public static void handleException(Exception e) {
        if (e instanceof NodeNotFoundException) {
            System.err.println("Node not found: " + e.getMessage());
        } else if (e instanceof InvalidDataFormatException) {
            System.err.println("Invalid data format: " + e.getMessage());
        } else if (e instanceof BaseException) {
            System.err.println("Handled custom exception: " + e.getMessage());
        } else if (e instanceof RuntimeException) {
            System.err.println("Runtime error: " + e.getMessage());
        } else if (e instanceof NumberFormatException) {
            System.err.println("Number format error: " + e.getMessage());
        } else if (e instanceof NullPointerException) {
            System.err.println("Null pointer error: " + e.getMessage()); 
        } else {
            System.err.println("An unexpected error occurred: " + (e.getMessage() != null ? e.getMessage() : "No additional details available."));
        }
    }
}
