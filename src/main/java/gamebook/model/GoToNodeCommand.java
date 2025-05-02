package gamebook.model;

/**
 * Represents a command that navigates to a specific node in a game book editor application.
 * This command interacts with the GameBookEditor to change the current node to the specified new node.
 * It encapsulates the operation of navigating to a node and provides metadata for replay and description.
 */
public class GoToNodeCommand implements Command {
    private final GameBookEditor editor;
    private final Node newNode;

    public GoToNodeCommand(GameBookEditor editor, Node newNode) {
        this.editor = editor;
        this.newNode = newNode;
    }

    @Override
    public void execute() {
        editor.goToNodeCmd(newNode.getId());
    }

    @Override
    public String getDescription() {
        return "Go to node " + newNode.getId();
    }

    @Override
    public String getReplayData() {
        return "goToNode " + newNode.getId();
    }
}

