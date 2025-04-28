package gamebook.error;

/**
 * Exception thrown when an invalid action is encountered during story parsing or execution.
 */
public class InvalidActionException extends RuntimeException {

    public InvalidActionException(String message) {
        super("Invalid action: " + message);
    }

    public InvalidActionException(String message, Throwable cause) {
        super("Invalid action: " + message, cause);
    }

    // Thrown when an action is malformed or does not follow the expected syntax
    public static InvalidActionException malformedAction(String actionText) {
        return new InvalidActionException("Malformed action syntax: \"" + actionText + "\".");
    }

    // Thrown when an action has an empty or null text
    public static InvalidActionException emptyActionText() {
        return new InvalidActionException("Action text cannot be empty.");
    }

    // Thrown when the target node ID is negative or invalid
    public static InvalidActionException invalidTargetId(int targetId) {
        return new InvalidActionException("Target node ID must be positive, but got: " + targetId);
    }

    // Thrown when an action points to a non-existent node
    public static InvalidActionException targetNodeDoesNotExist(int targetId) {
        return new InvalidActionException("Target node ID does not exist in the story: " + targetId);
    }

    // Thrown when an action is duplicated in the same node
    public static InvalidActionException duplicateAction(String actionText, int targetId) {
        return new InvalidActionException("Duplicate action detected: \"" + actionText + "\" -> " + targetId);
    }

    // Thrown when the action syntax is malformed or not parseable
    public static InvalidActionException malformedActionSyntax(String rawText) {
        return new InvalidActionException("Malformed action syntax: \"" + rawText + "\".");
    }

    // Thrown when an action is added to a node that does not support actions (e.g., end node)
    public static InvalidActionException actionNotAllowedHere(int nodeId) {
        return new InvalidActionException("Actions are not allowed in node ID: " + nodeId + ".");
    }

    public static InvalidActionException invalidActionIndex(int index, int nodeId) {
        return new InvalidActionException("Invalid action index " + index + " for node " + nodeId + ".");
    }

    public static InvalidActionException failedToAddAction(int nodeId, Throwable cause) {
        return new InvalidActionException("Failed to add action to node " + nodeId + ".", cause);
    }

    public static InvalidActionException failedToUpdateAction(int nodeId, int actionIndex, Throwable cause) {
        return new InvalidActionException("Failed to update action at index " + actionIndex + " in node " + nodeId + ".", cause);
    }

    public static InvalidActionException failedToGenerateDescription(int nodeId, Throwable cause) {
        return new InvalidActionException("Failed to generate description for node " + nodeId + ".", cause);
    }
}
