package gamebook.model;

import gamebook.error.StoryValidationException;

public class StoryMemento {
    private final Story storySnapshot;

    public StoryMemento(Story storyToSave) {
        if (storyToSave == null) {
            throw StoryValidationException.nullStoryForMemento();
        }

        Story snapshot = storyToSave.deepCopy();
        if (snapshot == null) {
            throw StoryValidationException.createNodeFailed(-1);
        }
        
        this.storySnapshot = snapshot;
    }

    public Story getSavedStory() {
        if (storySnapshot == null) {
            throw StoryValidationException.nullSnapshotAccess();
        }
        return storySnapshot;
    }
}
