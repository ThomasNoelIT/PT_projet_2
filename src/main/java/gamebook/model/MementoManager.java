package gamebook.model;

import java.util.Stack;

public class MementoManager {

    private Stack<Story> undoStack;
    private Stack<Story> redoStack;
    private Story currentStory;

    public MementoManager(Story initialStory) {
        this.currentStory = initialStory.deepCopy();
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public Story getCurrentStory() {
        return currentStory;
    }

    public void register() {
        undoStack.push(currentStory.deepCopy());
        redoStack.clear(); 
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public void undo() {
        if (!canUndo()) return;
        redoStack.push(currentStory.deepCopy());
        currentStory = undoStack.pop();
    }

    public void redo() {
        if (!canRedo()) return;
        undoStack.push(currentStory.deepCopy());
        currentStory = redoStack.pop();
    }

    public void reset(Story story) {
        this.currentStory = story.deepCopy();
        this.undoStack.clear();
        this.redoStack.clear();
    }
}
