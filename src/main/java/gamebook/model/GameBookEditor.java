package gamebook.model;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

import gamebook.exception.ExceptionHandler;
import gamebook.exception.InvalidDataFormatException;
import gamebook.exception.NodeNotFoundException;
import gamebook.util.FileParser;
import gamebook.util.FileWriter;


/**
 * The GameBookEditor class is a singleton that provides functionalities for creating,
 * editing, and managing an interactive game book story. It maintains the state of the
 * story and allows undo, redo, and revert operations for command management. The editor
 * provides tools to navigate between nodes, edit node content, modify actions, and
 * handle node ID changes.
 */
public class GameBookEditor {
    private static GameBookEditor instance;

    private Story story;
    private Node currentNode;

    private boolean isRedoing = false;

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

    public void openFile(String filePath) throws InvalidDataFormatException {
        try {
            this.story = FileParser.parseFile(filePath);
        } catch (IOException e) {
            ExceptionHandler.handleException(e);
            return;
        }
        this.currentNode = story.getNode(story.getStartId());

        // Clear les anciennes opérations
        historyManager.clear();
        history.clear();
        redoStack.clear();

        // Sauvegarder l’état initial juste après chargement
        historyManager.save(new StoryMemento(story.deepCopy(), currentNode.getId()));
    }

    public void save(String newPath) throws IOException {
        FileWriter.saveStoryToFile(story, newPath);
        story.setFilePath(newPath);
    }
    


    public void goToNode(int id) {
        if (!story.hasNode(id)) {
            currentNode = new Node(id, "New node");
            story.addNode(currentNode);
        } else {
            currentNode = story.getNode(id);
        }
        executeCommand(new GoToNodeCommand(this, currentNode));
    }

    public void goToNodeCmd(int id) {
        if (!story.hasNode(id)) {
            ExceptionHandler.handleException(new IllegalArgumentException("Node ID " + id + " does not exist."));
            return;
        }
        this.currentNode = story.getNode(id);
    }

    public Node getCurrentNode() {
        return this.currentNode;
    }

    public Story getStory() {
        return story;
    }

    public void setCurrentNodeText(String text) {
        if (currentNode == null) {
            ExceptionHandler.handleException(new NodeNotFoundException("No current node is selected."));
            return;
        }
        executeCommand(new EditNodeTextCommand(currentNode, text));
    }

    public void setAction(int index, int targetId, String label) {
        if (currentNode == null) {
            ExceptionHandler.handleException(new NodeNotFoundException("No current node is selected."));
            return;
        }
        Action action = new Action(label, targetId);
        executeCommand(new ModifyActionCommand(currentNode, index-1, action));
    }

    public void changeNodeIds(int from, int to, int diff) {
        executeCommand(new ModifyNodeIdsCommand(story, from, to, diff));
        // currentNode = story.getNode(currentNode.getId());

        int id = from + diff;
        if (!story.hasNode(id)) {
            currentNode = new Node(id, "New node");
            story.addNode(currentNode);
        } else {
            currentNode = story.getNode(id);
        }
        Command cmd = new GoToNodeCommand(this, currentNode);
        historyManager.save(new StoryMemento(story.deepCopy(), currentNode.getId()));
        cmd.execute();
        
    }

    private void executeCommand(Command cmd) {
        historyManager.save(new StoryMemento(story.deepCopy(), currentNode.getId()));
        cmd.execute();
        history.push(cmd);
        
        // Ne pas vider redoStack si la commande n'est pas un redo
        if (!isRedoing) {
            redoStack.clear(); // Reset redo after new command
        }
        isRedoing = false; // Reset the flag after executing a command
    }
    

    public void undo() {
        if (!history.isEmpty()) {
            Command cmd = history.pop();
            redoStack.push(cmd);
            StoryMemento memento = historyManager.undo();
            story = memento.getSavedStory();
            currentNode = story.getNode(memento.getCurrentNodeId());
        } else {
            System.err.println("No command to undo.");
        }
    }



    public void redo() {
        if (!redoStack.isEmpty()) {
            Command cmd = redoStack.pop();
            String[] tokens = cmd.getReplayData().split(" ");
            String command = tokens[0];

            isRedoing = true;

            try {
                switch (command) {
                    case "goToNode" -> {
                        int nodeId = Integer.parseInt(tokens[1]);
                        goToNode(nodeId);
                    }

                    case "editNodeText" -> {
                        int editId = Integer.parseInt(tokens[1]);
                        StringBuilder textBuilder = new StringBuilder();
                        for (int i = 2; i < tokens.length; i++) {
                            textBuilder.append(tokens[i]);
                            if (i < tokens.length - 1) textBuilder.append(" ");
                        }
                        currentNode = story.getNode(editId);
                        setCurrentNodeText(textBuilder.toString());
                    }

                    case "modifyAction" -> {
                        int actionIndex = Integer.parseInt(tokens[1]);
                        int targetId = Integer.parseInt(tokens[2]);
                        StringBuilder labelBuilder = new StringBuilder();
                        for (int i = 3; i < tokens.length; i++) {
                            labelBuilder.append(tokens[i]);
                            if (i < tokens.length - 1) labelBuilder.append(" ");
                        }
                        setAction(actionIndex, targetId, labelBuilder.toString());
                    }

                    case "modifyNodeIds" -> {
                        int from = Integer.parseInt(tokens[1]);
                        int to = Integer.parseInt(tokens[2]);
                        int diff = Integer.parseInt(tokens[3]);
                        changeNodeIds(from, to, diff);
                    }

                    case "createNode" -> {
                        int createId = Integer.parseInt(tokens[1]);
                        Node createdNode = new Node(createId, "");
                        story.addNode(createdNode);
                        currentNode = createdNode;
                    }

                    default -> System.err.println("Unknown redo command: " + command);
                }

            } catch (NumberFormatException e) {
                ExceptionHandler.handleException(e);
            }

            isRedoing = false;
        } else {
            System.err.println("No command to redo.");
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
        int index = 1;
        Iterator<Command> iterator = history.descendingIterator();
        while (iterator.hasNext()) {
            Command cmd = iterator.next();
            System.out.println(index + ") " + cmd.getDescription());
            index++;
        }
    }
    
    
}
