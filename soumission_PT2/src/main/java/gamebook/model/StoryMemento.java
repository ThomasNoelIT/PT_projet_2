package gamebook.model;

/**
 * The StoryMemento class is a part of the Memento design pattern, designed to preserve
 * and restore the state of a Story instance.
 * It captures a snapshot of a particular state of a Story, including the current active node,
 * allowing for the state to be saved and restored later.
 *
 * This class is immutable.
 */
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
