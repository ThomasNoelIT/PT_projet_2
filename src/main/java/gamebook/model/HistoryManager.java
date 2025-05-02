// package gamebook.model;
// import java.util.ArrayDeque;
// import java.util.Deque;

// public class HistoryManager {

//     private final Deque<StoryMemento> mementos = new ArrayDeque<>();

//     public void save(StoryMemento memento) {
//         mementos.push(memento);
//     }

//     public StoryMemento getLastSnapshot() {
//         return mementos.pop();
//     }

//     public boolean hasSnapshot() {
//         return !mementos.isEmpty();
//     }

//     public Story undo() {
//         if (hasSnapshot()) {
//             return mementos.pop().getSavedStory();
//         }
//         return null;
//     }

//     public Story redo() {
//         if (hasSnapshot()) {
//             return mementos.peek().getSavedStory();
//         }
//         return null;
//     }

//     public void clear() {
//         mementos.clear();
//     }
// }


package gamebook.model;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistoryManager {

    private final Deque<StoryMemento> undoStack = new ArrayDeque<>();
    private final Deque<StoryMemento> redoStack = new ArrayDeque<>();

    public void save(StoryMemento memento) {
        undoStack.push(memento);
        redoStack.clear(); // nouvelle action -> plus de redo possible
    }

    public Story undo() {
        if (undoStack.size() <= 1) {
            return undoStack.peek().getSavedStory(); // ne jamais retirer le tout dernier état
        }
        StoryMemento current = undoStack.pop();
        redoStack.push(current);
        return undoStack.peek().getSavedStory();
    }

    public Story redo() {
        if (redoStack.isEmpty()) {
            return null;
        }
        StoryMemento redoState = redoStack.pop();
        undoStack.push(redoState);
        return redoState.getSavedStory();
    }

    public void clear() {
        undoStack.clear();
        redoStack.clear();
    }
}
