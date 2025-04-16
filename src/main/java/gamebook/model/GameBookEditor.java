package gamebook.model;
package 
import java.util.ArrayDeque;

public class GameBookEditor {
    private static GameBookEditor instance;

    private Story story;
    private StoryNode currentNode;

    private final Deque<Command> history;
    private final Deque<Command> redoStack;
    
    private final HistoryManager historyManager;

    private GameBookEditor(){
        this.history = new ArrayDeque<>();
        this.redoStack = new ArrayDeque<>();
        this.historyManager = new HistoryManager();
    }

}
