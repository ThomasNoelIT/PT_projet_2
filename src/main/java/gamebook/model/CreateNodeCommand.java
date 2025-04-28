package gamebook.model;

import gamebook.error.StoryValidationException;

public class CreateNodeCommand implements Command {
    private final Story story;
    private final Node node;

    public CreateNodeCommand(Story story, int nodeId) {
        this.story = story;
        this.node = new Node(nodeId, "");
    }

    @Override
    public void execute() {
        try {
            story.addNode(node);
        } catch (IllegalArgumentException | IllegalStateException e) {
            throw StoryValidationException.createNodeFailed(node.getId());
        }
    }

    @Override
    public void redo(){
        execute();
    }

    @Override
    public String getDescription() {
        return "Create node " + node.getId();
    }
}
