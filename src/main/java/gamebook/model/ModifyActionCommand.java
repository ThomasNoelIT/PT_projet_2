package gamebook.model;

import gamebook.error.InvalidActionException;

public class ModifyActionCommand implements Command {
    private final Node node;
    private final Action action;
    private final Action oldAction;
    private final int actionIndex;

    public ModifyActionCommand(Node node, int actionIndex, Action action) {
        this.node = node;
        this.actionIndex = actionIndex;
        this.action = action;

        if (actionIndex < 0 || actionIndex >= node.getChoices().size()) {
            throw InvalidActionException.invalidActionIndex(actionIndex, node.getId());
        }
        this.oldAction = node.getChoices().get(actionIndex);
    }

    @Override
    public void execute() {
        if (oldAction == null) {
            try {
                node.addAction(action);  // Add new action
            } catch (Exception e) {
                throw InvalidActionException.failedToAddAction(node.getId(), e);
            }
        } else {
            try {
                node.updateAction(actionIndex, action);  // Update existing action
            } catch (Exception e) {
                throw InvalidActionException.failedToUpdateAction(node.getId(), actionIndex, e);
            }
        }
    }

    @Override
    public void redo() {
        execute();  // Safe since execute() already throws if needed
    }

    @Override
    public String getDescription() {
        try {
            return (oldAction == null ? "Add" : "Update") + " action to node " + node.getId() + ": " + action.getText();
        } catch (Exception e) {
            throw InvalidActionException.failedToGenerateDescription(node.getId(), e);
        }
    }
}
