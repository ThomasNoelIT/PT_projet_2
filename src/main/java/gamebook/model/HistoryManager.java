package gamebook.model;
import java.util.ArrayDeque;
import java.util.Deque;

import gamebook.error.InvalidHistoryException;

public class HistoryManager {

    private final Deque<StoryMemento> mementos = new ArrayDeque<>();

    public void save(StoryMemento memento) {
        try {
            if (memento != null) {
                mementos.push(memento);
            } else {
                throw InvalidHistoryException.nullMemento();
            }
        } catch (InvalidHistoryException e) {
            throw InvalidHistoryException.failedToSaveMemento();
        }
    }

    public StoryMemento getLastSnapshot() {
        try {
            return mementos.pop();
        } catch (Exception e) {
            throw InvalidHistoryException.failedToPopMemento();
        }
    }

    public boolean hasSnapshot() {
        try {
            return !mementos.isEmpty();
        } catch (Exception e) {
            throw InvalidHistoryException.nullMemento();
        }
    }

    public Story undo() {
        try {
            if (hasSnapshot()) {
                return mementos.pop().getSavedStory();
            } else {
                throw InvalidHistoryException.nullMemento();
            }
        } catch (InvalidHistoryException e) {
            throw InvalidHistoryException.failedToRestoreMemento();
        }
    }

    public void clear() {
        try {
            mementos.clear();
        } catch (Exception e) {
            throw InvalidHistoryException.failedToClearMemento();
        }
    }
}
