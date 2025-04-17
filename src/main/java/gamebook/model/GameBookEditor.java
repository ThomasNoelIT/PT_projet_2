package gamebook.model;
// or LinkedList if you're using that
import java.util.*;

import gamebook.util.FileParser;
import gamebook.util.FileWriter;

import java.io.IOException;


public class GameBookEditor {
    private static GameBookEditor instance;

    private Story story;
    private Node currentNode;

    private final Deque<Command> history;
    private final Deque<Command> redoStack;
    
    private final HistoryManager historyManager;

    private GameBookEditor(){
        this.history = new ArrayDeque<>();
        this.redoStack = new ArrayDeque<>();
        this.historyManager = new HistoryManager();
    }

    public static GameBookEditor getInstance(){
        if(instance == null){
            instance = new GameBookEditor();
        }

        return instance;
    }

    public void openFile(String filePath){
        try {
            this.story = FileParser.parseFile(filePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.currentNode = story.getNode(story.getStartId());

        // Clear les anciennes opérations
        historyManager.clear();
        history.clear();
        redoStack.clear();

        // Sauvegarder l’état initial juste après chargement
        historyManager.save(new StoryMemento(story.deepCopy()));
    }


    public void save() {
        FileWriter.writeToFile(story.getFilePath(), story);
    }

    public void save(String newPath) {
        FileWriter.writeToFile(newPath, story);
        story.setFilePath(newPath);
    }

    // ------------------------
    // Navigation
    // ------------------------

    public void goToNode(int id) {
        if (!story.hasNode(id)) {
            story.addNode(new Node(id, "New node"));
        }
        this.currentNode = story.getNode(id);
    }

    public void goToStartNode() {
        if(story.getNodes().size() == 0){
            story.addNode(new Node(0, "New start node"));
            story.setStartId(0);
        }
        goToNode(story.getStartId());
    }

    public Node getCurrentNode() {
        return currentNode;
    }

    public Story getStory() {
        return story;
    }

    // ------------------------
    // Edits (with commands)
    // ------------------------

    public void setCurrentNodeText(String text) {
        executeCommand(new EditNodeTextCommand(currentNode, text));
    }

    public void setAction(int index, int targetId, String label) {
        Action action = new Action(label, targetId); // Créer l'action avec le label et le targetId
        executeCommand(new ModifyActionCommand(currentNode, index-1, action));
    }

    public void changeNodeIds(int from, int to, int diff) {
        executeCommand(new ModifyNodeIdsCommand(story, from, to, diff));
    }


    // ------------------------
    // Command management
    // ------------------------

    private void executeCommand(Command cmd) {
        historyManager.save(new StoryMemento(story.deepCopy()));
        cmd.execute();
        history.push(cmd);
        redoStack.clear(); // Reset redo after new command
    }

    public void undo() {
        if (!history.isEmpty()) {
            Command cmd = history.pop();
            redoStack.push(cmd);
            story = historyManager.undo(); // restores full Story snapshot
            currentNode = story.getNode(currentNode.getId());
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            Command cmd = redoStack.pop();
            historyManager.save(new StoryMemento(story.deepCopy()));
            cmd.execute();
            history.push(cmd);
        }
    }

    public void revert(int index) {
        while (index-- > 0 && !history.isEmpty()) {
            undo();
        }
    }

    public void showHistory() {
        System.out.println("History:");
        System.out.println("0) Current");
        int i = 1;
        for (Command cmd : history) {
            System.out.println(i + ") " + cmd.getDescription());
            i++;
        }
    }
}
