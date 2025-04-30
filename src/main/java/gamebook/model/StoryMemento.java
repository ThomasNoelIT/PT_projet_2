package gamebook.model;

public class StoryMemento {
    private final Story storySnapshot;

    public StoryMemento(Story storyToSave) {
        this.storySnapshot = storyToSave.deepCopy(); // Assure un clone indépendant
    }

    public Story getSavedStory() {
        return storySnapshot;
    }
}
