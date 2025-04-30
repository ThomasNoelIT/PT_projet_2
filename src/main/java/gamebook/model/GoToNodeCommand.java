package gamebook.model;

import gamebook.error.NodeNotFoundException;

public class GoToNodeCommand implements Command {
    private final GameBookEditor editor;
    private final Node newNode;
    private Node previousNode;

    public GoToNodeCommand(GameBookEditor editor, Node newNode) {
        this.editor = editor;
        this.newNode = newNode;
    }

    @Override
    public void execute() {
        previousNode = editor.getCurrentNode(); // sauvegarde l'état avant changement
        editor.setCurrentNode(newNode);
    }

    @Override
    public void redo() {
        execute();
    }

    @Override
    public String getDescription() {
        return "Go to node " + newNode.getId();
    }

    public void undo() {
        editor.setCurrentNode(previousNode);
    }
}

