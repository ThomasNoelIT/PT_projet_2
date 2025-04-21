package gamebook.error;

public class InvalidHistoryException extends RuntimeException {

    public InvalidHistoryException(String message) {
        super("Invalid history: " + message);
    }

    // Thrown when the history is empty but an operation requires at least one visited node
    public static InvalidHistoryException emptyHistory() {
        return new InvalidHistoryException("The history is empty, but a previous step was required.");
    }

    // Thrown when trying to go back but there are no previous nodes
    public static InvalidHistoryException cannotGoBack() {
        return new InvalidHistoryException("Cannot go back, no previous node recorded.");
    }

    // Thrown when the sizes of visited nodes and actions are inconsistent
    public static InvalidHistoryException inconsistentHistory() {
        return new InvalidHistoryException("Mismatch between visited nodes and recorded actions.");
    }

    // Thrown when attempting to access a node at an invalid index
    public static InvalidHistoryException invalidIndex(int index) {
        return new InvalidHistoryException("Tried to access history at invalid index: " + index + ".");
    }

    // Thrown when the current node in the history does not match the expected one
    public static InvalidHistoryException unexpectedCurrentNode(int expectedId, int actualId) {
        return new InvalidHistoryException("Expected current node ID " + expectedId + " but got " + actualId + ".");
    }
}
