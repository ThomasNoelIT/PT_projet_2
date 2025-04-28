package gamebook.error;

public class IllegalArgumentException extends RuntimeException {

    public IllegalArgumentException(String message) {
        super("IllegalArgumentException: " + message);
    }

    public IllegalArgumentException(String message, Throwable cause) {
        super("IllegalArgumentException: " + message, cause);
    }

    public static IllegalArgumentException invalidNodeId(int id) {
        return new IllegalArgumentException("Invalid node identifier: \"" + id + "\". Expected an integer.");
    }

    public static IllegalArgumentException invalidActionText(String actionText) {
        return new IllegalArgumentException("Malformed action text: \"" + actionText + "\".");
    }

        // When the node text is null or empty
    public static IllegalArgumentException nullOrEmptyNodeText() {
        return new IllegalArgumentException("Node text cannot be null or empty.");
    }

    // When the choices list is null
    public static IllegalArgumentException nullChoicesList() {
        return new IllegalArgumentException("Choices list cannot be null.");
    }

    // When the choices list contains a null value
    public static IllegalArgumentException nullChoiceInList() {
        return new IllegalArgumentException("Choices list cannot contain null values.");
    }

    
}
