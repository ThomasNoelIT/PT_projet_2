package gamebook.exception;

public class ExceptionHandler {

    public static void handleException(Exception e) {
        if (e instanceof InvalidCommandException) {
            System.err.println("Invalid command: " + e.getMessage());
        } else if (e instanceof NodeNotFoundException) {
            System.err.println("Node not found: " + e.getMessage());
        } else if (e instanceof ActionNotFoundException) {
            System.err.println("Action not found: " + e.getMessage());
        } else if (e instanceof InvalidDataFormatException) {
            System.err.println("Invalid data format: " + e.getMessage());
        } else if (e instanceof ValidationException) {
            System.err.println("Validation error: " + e.getMessage());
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
