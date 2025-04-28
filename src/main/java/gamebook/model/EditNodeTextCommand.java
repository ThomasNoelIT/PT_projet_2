package gamebook.model;

import gamebook.error.*;

public class EditNodeTextCommand implements Command {
    private final Node node;
    private final String oldText;
    private final String newText;

    public EditNodeTextCommand(Node node, String newText) {
        if (node == null) {
            throw NodeNotFoundException.nullReference();
        }
        this.node = node;
        this.newText = newText;
        this.oldText = safeGetText(node);
    }

    @Override
    public void execute() {
        safeSetText(newText, "execute");
    }

    @Override
    public void redo() {
        safeSetText(newText, "redo");
    }

    @Override
    public String getDescription() {
        try {
            return "Edit text of node " + node.getId() + ": " + oldText + " -> " + newText;
        } catch (Exception e) {
            throw NodeNotFoundException.byId(node.getId());
        }
    }

    private void safeSetText(String text, String context) {
        try {
            node.setText(text);
        } catch (Exception e) {
            throw NodeNotFoundException.failedToSetText(context, e);
        }
    }

    private String safeGetText(Node node) {
        try {
            return node.getText();
        } catch (Exception e) {
            throw NodeNotFoundException.failedToGetText(e);
        }
    }
}
