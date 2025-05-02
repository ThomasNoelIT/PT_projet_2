package gamebook.model;

public class ModifyActionCommand implements Command {
    private final Node node;
    private final Action action;
    private final Action oldAction;
    private final int actionIndex;

    public ModifyActionCommand(Node node, int actionIndex, Action action) {
        this.node = node;
        this.actionIndex = actionIndex;
        this.action = action;
        this.oldAction = actionIndex >= 0 && actionIndex < node.getChoices().size() ? node.getChoices().get(actionIndex) : null;
    }

    @Override
    public void execute() {
        if (oldAction == null) {
            node.addAction(action);  // Add new action
        } else {
            node.updateAction(actionIndex, action);  // Update existing action
        }
    }


    @Override
    public String getDescription() {
        return (oldAction == null ? "Add" : "Update") + " action to node " + node.getId() + ": " + action.getText() + " (-> Node " + action.getTargetId() + ")";
    }

    @Override
    public String getReplayData() {
        return "modifyAction " + (actionIndex + 1) + " " + action.getTargetId() + " " + action.getText();
    }


}

