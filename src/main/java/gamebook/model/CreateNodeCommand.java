package gamebook.model;

public class CreateNodeCommand implements Command {
    private Story story;
    private Node node;

    public CreateNodeCommand(Story story, int nodeId) {
        this.story = story;
        this.node = new Node(nodeId, "");
    }

    @Override
    public void execute() {
        story.addNode(node);
    }

    @Override
    public void redo() {
        execute();
    }

    @Override
    public String getDescription() {
        return "Create node " + node.getId();
    }
}

