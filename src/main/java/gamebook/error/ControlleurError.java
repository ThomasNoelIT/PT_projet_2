package gamebook.error;

public class ControlleurError extends RuntimeException {

    public ControlleurError(String message) {
        super("ControlleurError: " + message);
    }

    public ControlleurError(String message, Throwable cause) {
        super("ControlleurError: " + message, cause);
    }

    // Erreurs spécifiques
    public static ControlleurError invalidNodeId(int id) {
        return new ControlleurError("Invalid node identifier: \"" + id + "\". Expected an integer.");
    }

    public static ControlleurError invalidActionText(String actionText) {
        return new ControlleurError("Malformed action text: \"" + actionText + "\".");
    }

    public static ControlleurError nullOrEmptyNodeText() {
        return new ControlleurError("Node text cannot be null or empty.");
    }

    public static ControlleurError nullChoicesList() {
        return new ControlleurError("Choices list cannot be null.");
    }

    public static ControlleurError nullChoiceInList() {
        return new ControlleurError("Choices list cannot contain null values.");
    }
    
    public static ControlleurError nullOrEmptyFilePath() {
        return new ControlleurError("File path cannot be null or empty.");
    }

    public static ControlleurError noCurrentNode() {
        return new ControlleurError("No current node found.");
    }

    public static ControlleurError nullOrEmptyText() {
        return new ControlleurError("Text cannot be null or empty.");
    }

    public static ControlleurError nullOrEmptyActionLabel() {
        return new ControlleurError("Action label cannot be null or empty.");
    }

    public static ControlleurError nodeDoesNotExist(int id) {
        return new ControlleurError("Node with ID \"" + id + "\" does not exist.");
    }

    // Nouvelles méthodes pour les erreurs de traitement
    public static ControlleurError errorLoadingFile(Exception e) {
        return new ControlleurError("Error loading file.", e);
    }

    public static ControlleurError errorGettingCurrentNode(Exception e) {
        return new ControlleurError("Error getting current node.", e);
    }

    public static ControlleurError errorSettingNodeText(Exception e) {
        return new ControlleurError("Error setting node text.", e);
    }

    public static ControlleurError errorSettingAction(Exception e) {
        return new ControlleurError("Error setting action.", e);
    }

    public static ControlleurError errorNavigatingToNode(Exception e) {
        return new ControlleurError("Error navigating to node.", e);
    }

    public static ControlleurError errorSavingFile(Exception e) {
        return new ControlleurError("Error saving file.", e);
    }

    public static ControlleurError errorUndoingAction(Exception e) {
        return new ControlleurError("Error undoing action.", e);
    }

    public static ControlleurError errorRedoingAction(Exception e) {
        return new ControlleurError("Error redoing action.", e);
    }

    public static ControlleurError errorShowingHistory(Exception e) {
        return new ControlleurError("Error showing history.", e);
    }

    // CLI

    public static ControlleurError invalidMenuOption(String choice) {
        return new ControlleurError("Invalid menu option chosen: " + choice);
    }

    public static ControlleurError failedToLoadFile(Exception e) {
        return new ControlleurError("Failed to load the file.", e);
    }

    public static ControlleurError failedToViewCurrentNode(Exception e) {
        return new ControlleurError("Failed to view the current node.", e);
    }

    public static ControlleurError failedToEditCurrentNodeText(Exception e) {
        return new ControlleurError("Failed to edit current node text.", e);
    }

    public static ControlleurError failedToSetAction(Exception e) {
        return new ControlleurError("Failed to set the action.", e);
    }

    public static ControlleurError failedToGoToNode(Exception e) {
        return new ControlleurError("Failed to go to the node.", e);
    }

    public static ControlleurError failedToSaveStory(Exception e) {
        return new ControlleurError("Failed to save the story.", e);
    }

    public static ControlleurError formatNumber(Exception e) {
        return new ControlleurError("Invalid number format.", e);
    }

    public static ControlleurError failedToUndo(Exception e) {
        return new ControlleurError("Failed to undo the last action.", e);
    }
    public static ControlleurError failedToRedo(Exception e) {
        return new ControlleurError("Failed to redo the last action.", e);
    }
    public static ControlleurError failedToShowHistory(Exception e) {
        return new ControlleurError("Failed to show the history.", e);
    }

    
}
