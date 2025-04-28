package gamebook.error;

/**
 * Exception thrown when there are issues related to the story navigation history.
 */
public class InvalidHistoryException extends RuntimeException {

    public InvalidHistoryException(String message) {
        super("Invalid history: " + message);
    }

    public InvalidHistoryException(String message, Throwable cause) {
        super("Invalid history: " + message, cause);
    }

    // Thrown when the history is empty but an operation requires at least one visited node
    public static InvalidHistoryException emptyHistory() {
        return new InvalidHistoryException("The history is empty, but a previous step was required.");
    }

    // Thrown when trying to go back but there are no previous nodes
    public static InvalidHistoryException cannotGoBack() {
        return new InvalidHistoryException("Cannot go back, no previous node recorded.");
    }

    // Thrown when attempting to access a node at an invalid index
    public static InvalidHistoryException invalidIndex(int index) {
        return new InvalidHistoryException("Tried to access history at invalid index: " + index + ".");
    }

    // Thrown when the current node in the history does not match the expected one
    public static InvalidHistoryException unexpectedCurrentNode(int expectedId, int actualId) {
        return new InvalidHistoryException("Expected current node ID " + expectedId + " but got " + actualId + ".");
    }

    public static InvalidHistoryException nullNodeRecorded() {
        return new InvalidHistoryException("Tried to record a null node in history.");
    }

    public static InvalidHistoryException nullNodeWithoutAction() {
        return new InvalidHistoryException("Tried to record a null node (without action) in history.");
    }

    public static InvalidHistoryException nullVisitedNodesList() {
        return new InvalidHistoryException("Visited nodes list cannot be null.");
    }

    public static InvalidHistoryException nullNodeInVisitedList() {
        return new InvalidHistoryException("Visited nodes list contains null.");
    }

    public static InvalidHistoryException nullChoicesList() {
        return new InvalidHistoryException("Choices list cannot be null.");
    }

    public static InvalidHistoryException nullActionInChoicesList() {
        return new InvalidHistoryException("Choices list contains null.");
    }

    public static InvalidHistoryException actionInChoicesListNull() {
        return new InvalidHistoryException("Action in choices list cannot be null.");
    }

    public static InvalidHistoryException listVisitedNodesNull() {
        return new InvalidHistoryException("Visited nodes list cannot be null.");
    }

    public static InvalidHistoryException inconsistentHistory() {
        return new InvalidHistoryException("Inconsistent history: number of visited nodes does not match number of choices.");
    }

    public static InvalidHistoryException nullMemento() {
        return new InvalidHistoryException("Memento cannot be null.");
    }

    public static InvalidHistoryException failedToSaveMemento() {
        return new InvalidHistoryException("Failed to save memento.");
    }

    public static InvalidHistoryException failedToRestoreMemento() {
        return new InvalidHistoryException("Failed to restore memento.");
    }

    public static InvalidHistoryException failedToPopMemento() {
        return new InvalidHistoryException("Failed to pop memento.");
    }

    public static InvalidHistoryException mementoException(String message) {
        return new InvalidHistoryException("Memento exception: " + message);
    }

    public static InvalidHistoryException failedToClearMemento() {
        return new InvalidHistoryException("Failed to clear memento.");
    }

    
}
