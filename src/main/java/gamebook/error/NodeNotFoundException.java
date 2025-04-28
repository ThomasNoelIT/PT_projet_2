package gamebook.error;

/**
 * Exception thrown when a requested node is not found in the story or history.
 */
public class NodeNotFoundException extends RuntimeException {

    public NodeNotFoundException(String message) {
        super("Node not found: " + message);
    }

    public NodeNotFoundException(String message, Throwable cause) {
        super("Node not found: " + message, cause);
    }

    // Thrown when trying to access a node that does not exist by its ID
    public static NodeNotFoundException byId(int nodeId) {
        return new NodeNotFoundException("No node exists with ID " + nodeId + ".");
    }

    // Thrown when a node reference is expected but is null
    public static NodeNotFoundException nullReference() {
        return new NodeNotFoundException("Expected a node reference but got null.");
    }

    // Thrown when the start node ID is invalid or missing in the story file
    public static NodeNotFoundException missingStartNode(int startId) {
        return new NodeNotFoundException("Start node with ID " + startId + " is not defined in the story.");
    }

    // Thrown when following an action that points to a non-existent node
    public static NodeNotFoundException unreachableNode(int targetId) {
        return new NodeNotFoundException("Target node with ID " + targetId + " is not reachable or not defined.");
    }

    // Thrown when searching for a node in the history but not found
    public static NodeNotFoundException inHistory(int nodeId) {
        return new NodeNotFoundException("Node with ID " + nodeId + " was not found in the user's history.");
    }

    public static NodeNotFoundException failedToSetText(String context, Throwable cause) {
        return new NodeNotFoundException("Failed to set text during " + context + ".", cause);
    }
    
    public static NodeNotFoundException failedToGetText(Throwable cause) {
        return new NodeNotFoundException("Failed to get text from node.", cause);
    }

    // Thrown when trying to modify a node ID but the node is missing or cannot be updated
    public static NodeNotFoundException cannotModifyId(int nodeId, Throwable cause) {
        return new NodeNotFoundException("Cannot modify node ID for node " + nodeId + ".", cause);
    }

    // Thrown when a node is missing during ID modification (more specific than byId)
    public static NodeNotFoundException missingDuringModification(int nodeId) {
        return new NodeNotFoundException("Node with ID " + nodeId + " is missing during ID modification.");
    }

}
