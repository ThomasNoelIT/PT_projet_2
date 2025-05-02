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
        historyManager.save(new StoryMemento(story.deepCopy()));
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
    

    public void goToStartNode() {
        if(story.getNodes().isEmpty()){
            story.addNode(new Node(0, "New start node"));
            story.setStartId(0);
        }
        goToNode(story.getStartId());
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
    }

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
        } else {
            System.err.println("No command to undo.");
        }
    }

    // public void redo() {
    //     // print redo stack 
    //     // System.out.println("Redo stack:");
    //     // for (Command cmd : redoStack) {
    //     //     System.out.println(cmd.getDescription());
    //     // }
    //     if (!redoStack.isEmpty()) {
    //         Command cmd = redoStack.pop();
    //         history.push(cmd);

    //         System.err.println("Redoing: " + cmd.getDescription());
    //         story = historyManager.redo();  // nouvelle méthode à ajouter
    //         // cmd.execute();
    //         // history.push(cmd);
    //         currentNode = story.getNode(currentNode.getId());
    //     } else {
    //         System.err.println("No command to redo.");
    //     }
    // }
    // public void redo() {
    //     if (!redoStack.isEmpty()) {
    //         Command cmd = redoStack.pop();
    //         cmd.execute(); // Très important : appliquer la commande
    //         history.push(cmd);
    //         story = historyManager.redo();
    //         story.printStory();
    //         // historyManager.save(new StoryMemento(story.deepCopy())); // Sauver l’état après exécution
    //         currentNode = story.getNode(currentNode.getId());

    //         System.err.println("Redoing: " + cmd.getDescription());
    //         // Afficher la description de la node actuelle
    //         // System.out.println("Current node: " + currentNode.getId() + " - " + currentNode.getText() + " - " + currentNode.getChoices().size() + " actions");
    //         // action de la node actuelle
    //         for (Action action : currentNode.getChoices()) {
    //             System.out.println("Action: " + action.getText() + " -> Node " + action.getTargetId());
    //         }

    //     } else {
    //         System.err.println("No command to redo.");
    //     }
    // }
    
    public void redo() {
        if (!redoStack.isEmpty()) {
            Command cmd = redoStack.pop();
            cmd.execute(); 
            history.push(cmd); 
            historyManager.save(new StoryMemento(story.deepCopy()));
            currentNode = story.getNode(currentNode.getId());
    
            System.out.println("Redoing: " + cmd.getDescription());
   
            for (Action action : currentNode.getChoices()) {
                System.out.println("Action: " + action.getText() + " -> Node " + action.getTargetId());
            }
    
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
