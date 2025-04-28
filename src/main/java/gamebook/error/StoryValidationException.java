package gamebook.error;

/**
 * Exception thrown when a story fails validation checks.
 */
public class StoryValidationException extends RuntimeException {

    public StoryValidationException(String message) {
        super("Story validation error: " + message);
    }

    public StoryValidationException(String message, Throwable cause) {
        super("Story validation error: " + message, cause);
    }

    // When the story has no nodes at all
    public static StoryValidationException emptyStory() {
        return new StoryValidationException("The story contains no nodes.");
    }

    // When the start node ID doesn't exist in the map
    public static StoryValidationException startNodeMissing(int startId) {
        return new StoryValidationException("The start node with ID " + startId + " is missing.");
    }

    // When a node refers to a target ID that doesn't exist
    public static StoryValidationException invalidTargetId(int sourceNodeId, int targetId) {
        return new StoryValidationException("Node " + sourceNodeId + " has an action pointing to a non-existent target node ID " + targetId + ".");
    }

    // When a node has malformed or missing data
    public static StoryValidationException malformedNode(int nodeId) {
        return new StoryValidationException("Node " + nodeId + " is malformed or missing required data.");
    }

    // When circular references are detected (optional depending on your model)
    public static StoryValidationException circularReferenceDetected() {
        return new StoryValidationException("Circular reference detected in story nodes.");
    }

    // When a node contains no actions but is not an end node (optional rule)
    public static StoryValidationException unreachableOrDeadEnd(int nodeId) {
        return new StoryValidationException("Node " + nodeId + " has no outgoing actions and may be a dead end.");
    }

    // When multiple nodes have the same ID
    public static StoryValidationException duplicateNodeId(int nodeId) {
        return new StoryValidationException("Duplicate node ID detected: " + nodeId + ".");
    }

    public static StoryValidationException createNodeFailed (int nodeId) {
        return new StoryValidationException("Failed to create node with ID " + nodeId + ".");
    }

    // When trying to create a memento from a null story
    public static StoryValidationException nullStoryForMemento() {
        return new StoryValidationException("Cannot create a memento from a null story.");
    }
    
    // When trying to retrieve a saved story but the snapshot is null
    public static StoryValidationException nullSnapshotAccess() {
        return new StoryValidationException("Attempted to retrieve a null story snapshot.");
    }
    
}
