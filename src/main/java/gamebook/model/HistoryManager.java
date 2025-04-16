package gamebook.model;
import java.util.Deque;
import java.util.ArrayDeque;

public class HistoryManager {

    private final Deque<Memento> mementos = new ArrayDeque<>();

    public void save(Memento memento) {
        mementos.push(memento);
    }

    public Memento getLastSnapshot() {
        return mementos.pop();
    }

    public boolean hasSnapshot() {
        return !mementos.isEmpty();
    }

    public Story undo() {
        if (hasSnapshot()) {
            return mementos.pop().getSavedState();
        }
        return null;
    }

    public void clear() {
        mementos.clear();
    }
}

