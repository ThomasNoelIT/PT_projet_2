package gamebook.model;

/**
 * Represents a command to create a new node in a story.
 * This command encapsulates the logic required to add a new node with
 * a unique identifier to the specified story.
 *
 * The new node is initialized with an empty text value and can be further customized after creation.
 * The command can generate a textual description and replay data for implementing history or undo functionality.
 *
 * Responsibilities:
 * - Adds a new node to the specified story.
 * - Provides a description of the command for logging or debugging purposes.
 * - Creates replay data that allows reconstructing the command's operation in scenarios like undo/redo or replay functionality.
 *
 * Implements the {@code Command} interface.
 */
public class CreateNodeCommand implements Command {
    private final Story story;
    private final Node node;

    public CreateNodeCommand(Story story, int nodeId) {
        this.story = story;
        this.node = new Node(nodeId, "");
    }

    @Override
    public void execute() {
        story.addNode(node);
    }

    @Override
    public String getDescription() {
        return "Create node " + node.getId();
    }

    @Override
    public String getReplayData() {
        return "createNode " + node.getId() + " " + node.getText();
    }
}

