package gamebook.error;

public class NodeNotFoundException extends RuntimeException {

    public NodeNotFoundException(String message) {
        super("Node not found: " + message);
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
}
