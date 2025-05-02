package gamebook.model;

/**
 * Represents a command to modify an action for a given node within a directed graph structure
 * often used in narrative systems or decision trees. This command either adds a new action to
 * a node or updates an existing action at a specified index.
 *
 * The command encapsulates the following:
 * - The node being modified.
 * - The action being added or updated.
 * - The index within the node's action list where the modification occurs.
 * - The prior state of the action, if applicable, for reference and comparison.
 *
 * Implements the {@link Command} interface to provide execution behavior, descriptive metadata,
 * and replayability for logging or undo/redo mechanisms.
 *
 * Constructor Parameters:
 * - node: The {@code Node} instance where the action will be modified.
 * - actionIndex: The index of the action being updated. If negative or out of bounds, a new action is added.
 * - action: The {@code Action} instance to be added or updated.
 *
 * Key Methods:
 * - {@code execute()}: Executes the add or update operation on the node.
 * - {@code getDescription()}: Returns a descriptive string about the action's modification.
 * - {@code getReplayData()}: Encodes the action's modification details for replay or logging purposes.
 */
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

