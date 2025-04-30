package gamebook.model;
import java.util.Deque;
import java.util.ArrayDeque;

public class HistoryManager {

    private final Deque<StoryMemento> mementos = new ArrayDeque<>();

    public void save(StoryMemento memento) {
        mementos.push(memento);
    }

    public StoryMemento getLastSnapshot() {
        return mementos.pop();
    }

    public boolean hasSnapshot() {
        return !mementos.isEmpty();
    }

    public Story undo() {
        if (hasSnapshot()) {
            return mementos.pop().getSavedStory();
        }
        return null;
    }

    public void clear() {
        mementos.clear();
    }
}

