package gamebook.model;
import java.util.Deque;
import java.util.ArrayDeque; // or LinkedList if you're using that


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
