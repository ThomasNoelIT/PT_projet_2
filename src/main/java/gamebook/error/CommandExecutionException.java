package gamebook.error;

public class CommandExecutionException extends RuntimeException {

    public CommandExecutionException(String message) {
        super("Command execution error: " + message);
    }

    public CommandExecutionException(String message, Throwable cause) {
        super("Command execution error: " + message, cause);
    }
    


    // When a user inputs an invalid option that doesn't exist in the menu
    public static CommandExecutionException invalidMenuOption(String choice) {
        return new CommandExecutionException("Invalid menu option chosen: " + choice);
    }

    // When loading a file fails due to an invalid path or other IO issues
    public static CommandExecutionException fileLoadError(String path) {
        return new CommandExecutionException("Failed to load the file from path: " + path);
    }

    // When attempting to view or interact with a node that doesn't exist
    public static CommandExecutionException nodeNotFound(int nodeId) {
        return new CommandExecutionException("Node with ID " + nodeId + " not found.");
    }

    // When a user provides invalid input for a node ID or action index
    public static CommandExecutionException invalidNodeId(int nodeId) {
        return new CommandExecutionException("Invalid node ID provided: " + nodeId);
    }

    // When trying to set an action with invalid index or target node
    public static CommandExecutionException invalidActionInput(int index, int targetId) {
        return new CommandExecutionException("Invalid action input at index " + index + " for target node " + targetId);
    }

    // When trying to go to a node that is not reachable or non-existent
    public static CommandExecutionException unreachableNode(int nodeId) {
        return new CommandExecutionException("Attempted to go to an unreachable or non-existent node with ID " + nodeId);
    }

    // When an error occurs during saving the story, like a file save issue
    public static CommandExecutionException fileSaveError(String path) {
        return new CommandExecutionException("Failed to save the story to the path: " + path);
    }

    // When an error occurs during saving the story, like a file save issue with a cause
    public static CommandExecutionException fileSaveError(String path, Throwable cause) {
        return new CommandExecutionException("Failed to save the story to the path: " + path, cause);
    }

    // When an undo or redo operation fails due to invalid state
    public static CommandExecutionException historyOperationFailed(String operation) {
        return new CommandExecutionException("The " + operation + " operation failed due to invalid state.");
    }

    // When a command cannot be executed due to invalid parameters or state
    public static CommandExecutionException invalididTarget(int id) {
        return new CommandExecutionException("Invalid target ID: " + id);
    }
}
