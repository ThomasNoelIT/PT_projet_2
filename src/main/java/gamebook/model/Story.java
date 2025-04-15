package gamebook.model;

import java.util.List;

public class Story {
    private List<StoryNode> nodes;
    private int startId;

    public Story(List<StoryNode> nodes, int startId) {
        this.nodes = nodes;
        this.startId = startId;
    }

    public List<StoryNode> getNodes() {
        return nodes;
    }

    public int getStartId() {
        return startId;
    }

    public void setNodes(List<StoryNode> nodes) {
        this.nodes = nodes;
    }

    public void setStartId(int startId) {
        this.startId = startId;
    }
}
