package gamebook.model;

import java.util.HashMap;
import java.util.Map;

public class ModifyNodeIdsCommand implements Command {
    private final Story story;
    private final int from;
    private final int to;
    private final int diff;
    private final Map<Integer, Integer> oldNodeIds;

    public ModifyNodeIdsCommand(Story story, int from, int to, int diff) {
        this.story = story;
        this.from = from;
        this.to = to;
        this.diff = diff;
        this.oldNodeIds = new HashMap<>();
    }

    @Override
    public void execute() {
        for (int i = from; i <= to; i++) {
            Node node = story.getNode(i);
            if (node != null) {
                oldNodeIds.put(i, node.getId());
                node.setId(node.getId() + diff);
            }
        }
    }

    @Override
    public void redo() {
        execute();  // Re-execute the same operation
    }

    @Override
    public String getDescription() {
        return "Modify node IDs from " + from + " to " + to + " by " + diff;
    }
}

