package gamebook.model;

/**
 * Command implementation for editing the text of a {@link Node}.
 * This class encapsulates the logic to update the text of a specific node
 * and provides relevant metadata and replay information for the operation.
 */
public class EditNodeTextCommand implements Command {
    private final Node node;
    private final String oldText;
    private final String newText;

    public EditNodeTextCommand(Node node, String newText) {
        this.node = node;
        this.newText = newText;
        this.oldText = node.getText();
    }

    @Override
    public void execute() {
        node.setText(newText);
    }

    @Override
    public String getDescription() {
        return "Edit text of node " + node.getId() + ": " + oldText + " -> " + newText;
    }

    @Override
    public String getReplayData() {
        return "editNodeText " + node.getId() + " " + newText;
    }
}

