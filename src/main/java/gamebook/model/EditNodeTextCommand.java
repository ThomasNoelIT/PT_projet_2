package gamebook.model;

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


    // @Override
    // public void redo() {
    //     node.setText(newText);
    // }

    @Override
    public String getDescription() {
        return "Edit text of node " + node.getId() + ": " + oldText + " -> " + newText;
    }

    @Override
    public String getReplayData() {
        return "editNodeText " + node.getId() + " " + newText;
    }
}

