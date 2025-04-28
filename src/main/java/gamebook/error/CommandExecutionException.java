package gamebook.error;

/**
 * Exception thrown when an error occurs during the execution of a command.
 */
public class CommandExecutionException extends RuntimeException {

    public CommandExecutionException(String message) {
        super("CommandExecutionException: " + message);
    }

    public CommandExecutionException(String message, Throwable cause) {
        super("CommandExecutionException: " + message, cause);
    }

    public static CommandExecutionException invalidMenuOption(String choice) {
        return new CommandExecutionException("Invalid menu option chosen: " + choice);
    }

    public static CommandExecutionException fileLoadError(String path) {
        return new CommandExecutionException("Failed to load the file from path: " + path);
    }

    public static CommandExecutionException nodeNotFound(int nodeId) {
        return new CommandExecutionException("Node with ID " + nodeId + " not found.");
    }

    public static CommandExecutionException invalidNodeId(int nodeId) {
        return new CommandExecutionException("Invalid node ID provided: " + nodeId);
    }

    public static CommandExecutionException invalidActionInput(int index, int targetId) {
        return new CommandExecutionException("Invalid action input at index " + index + " for target node " + targetId);
    }

    public static CommandExecutionException unreachableNode(int nodeId) {
        return new CommandExecutionException("Attempted to go to an unreachable or non-existent node with ID " + nodeId + ".");
    }

    public static CommandExecutionException fileSaveError(String path) {
        return new CommandExecutionException("Failed to save the story to the path: " + path);
    }

    public static CommandExecutionException historyOperationFailed(String operation) {
        return new CommandExecutionException("The " + operation + " operation failed due to invalid state.");
    }

    public static CommandExecutionException invalidTargetId(int id) {
        return new CommandExecutionException("Invalid target ID: " + id);
    }

    // === Specific failure methods for each Command ===

    public static CommandExecutionException failedToCreateNode(int nodeId) {
        return new CommandExecutionException("Failed to create node with ID: " + nodeId);
    }

    public static CommandExecutionException failedToEditNodeText(int nodeId) {
        return new CommandExecutionException("Failed to edit text for node with ID: " + nodeId);
    }

    public static CommandExecutionException failedToGoToNode(int nodeId) {
        return new CommandExecutionException("Failed to go to node with ID: " + nodeId);
    }

    public static CommandExecutionException failedToModifyAction(int nodeId, int actionIndex) {
        return new CommandExecutionException("Failed to modify action at index " + actionIndex + " in node with ID: " + nodeId);
    }

    public static CommandExecutionException failedToModifyNodeIds(int fromId, int toId) {
        return new CommandExecutionException("Failed to modify node IDs from " + fromId + " to " + toId);
    }

    public static CommandExecutionException failedToUndo() {
        return new CommandExecutionException("Failed to undo the last operation.");
    }

    public static CommandExecutionException failedToRedo() {
        return new CommandExecutionException("Failed to redo the last undone operation.");
    }

    public static CommandExecutionException failedToRevert(int steps) {
        return new CommandExecutionException("Failed to revert " + steps + " step(s) in the history.");
    }

    public static CommandExecutionException failedToExecuteCommand(String description) {
        return new CommandExecutionException("Failed to execute command: " + description);
    }

    public static CommandExecutionException failedToSaveStoryHistory() {
        return new CommandExecutionException("Failed to save the story state into history.");
    }

    public static CommandExecutionException failedToParseFile(String filePath) {
        return new CommandExecutionException("Failed to parse the file at path: " + filePath);
    }

    public static CommandExecutionException failedToSaveHistory(String filePath) {
        return new CommandExecutionException("Failed to save the history to the file at path: " + filePath);
    }

    public static CommandExecutionException failedToLoadHistory(String filePath) {
        return new CommandExecutionException("Failed to load the history from the file at path: " + filePath);
    }

    public static CommandExecutionException failedToGetHistoryDescription() {
        return new CommandExecutionException("Failed to get the history description.");
    }

}
