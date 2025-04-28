package gamebook.model;

import gamebook.error.NodeNotFoundException;

public class GoToNodeCommand implements Command {
    private final GameBookEditor editor;
    private final Node newNode;

    public GoToNodeCommand(GameBookEditor editor, Node newNode) {
        this.editor = editor;
        this.newNode = newNode;
    }

    @Override
    public void execute() {
        try {
            editor.goToNode(newNode.getId());
        } catch (Exception e) {
            throw NodeNotFoundException.byId(newNode.getId());
        }
    }

    @Override
    public void redo() {
        execute();
    }

    @Override
    public String getDescription() {
        try {
            return "Go to node " + newNode.getId();
        } catch (Exception e) {
            throw NodeNotFoundException.byId(newNode.getId());
        }
    }
}
