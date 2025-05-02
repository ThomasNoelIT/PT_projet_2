package gamebook.model;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Manages the history of operations in the form of undo functionality
 * for the Story object. This class acts as a caretaker in the Memento
 * design pattern, storing the current state of the story in a stack
 * to allow state restoration.
 *
 * The HistoryManager keeps track of story states and allows undoing
 * the most recent changes. Each state is stored as a {@code StoryMemento}.
 */
public class HistoryManager {

    private final Deque<StoryMemento> undoStack = new ArrayDeque<>();

    public void save(StoryMemento memento) {
        undoStack.push(memento);
    }

    public StoryMemento undo() {
        return undoStack.peek();
    }

    public void clear() {
        undoStack.clear();
    }
}
