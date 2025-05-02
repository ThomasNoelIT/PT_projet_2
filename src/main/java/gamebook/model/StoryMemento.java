package gamebook.model;

public class StoryMemento {
    private final Story storySnapshot;
    private final int currentNodeId;

    public StoryMemento(Story storySnapshot, int currentNodeId) {
        this.storySnapshot = storySnapshot;
        this.currentNodeId = currentNodeId;
    }

    public Story getSavedStory() {
        return storySnapshot;
    }

    public int getCurrentNodeId() {
        return currentNodeId;
    }
}
