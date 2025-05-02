package gamebook.model;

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

    // @Override
    // public void redo() {
    //     execute();
    // }

    @Override
    public String getDescription() {
        return "Create node " + node.getId();
    }

    @Override
    public String getReplayData() {
        return "createNode " + node.getId() + " " + node.getText();
    }
}

