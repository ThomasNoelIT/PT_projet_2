package gamebook.model;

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

    // @Override
    // public void redo() {
    //     execute();
    // }

    @Override
    public String getDescription() {
        return "Go to node " + newNode.getId();
    }

    @Override
    public String getReplayData() {
        return "goToNode " + newNode.getId();
    }
}

