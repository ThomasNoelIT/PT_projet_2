package gamebook.model;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

import gamebook.error.CommandExecutionException;
import gamebook.error.FileFormatException;
import gamebook.error.InvalidActionException;
import gamebook.error.NodeNotFoundException;
import gamebook.error.StoryValidationException;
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

    public void openFile(String filePath) throws FileFormatException, StoryValidationException , CommandExecutionException {
        try {
            this.story = FileParser.parseFile(filePath);
        } catch (IOException e) {
            throw CommandExecutionException.failedToParseFile(filePath);
        }

        try {
            this.currentNode = story.getNode(story.getStartId());
        } catch (Exception e) {
            throw StoryValidationException.startNodeMissing(story.getStartId());
        }

        try {
            historyManager.clear();
            history.clear();
            redoStack.clear();
            historyManager.save(new StoryMemento(story.deepCopy()));
        } catch (Exception e) {
            throw CommandExecutionException.failedToSaveStoryHistory();
        }
    }

    public void save(String newPath) throws FileFormatException, CommandExecutionException {
        if (newPath == null || newPath.isEmpty()) {
            throw FileFormatException.filePathError(newPath);
        }
        try {
            try {
                FileWriter.saveStoryToFile(story, newPath);
            } catch (FileFormatException | IOException e) {
                throw CommandExecutionException.fileSaveError(newPath);
            }
            story.setFilePath(newPath);
        } catch (CommandExecutionException e) {
            throw CommandExecutionException.fileSaveError(newPath);
        }
    }

    public void goToNode(int id) {
        try {
            Node node = story.hasNode(id) ? story.getNode(id) : new Node(id, "New node");
            if (!story.hasNode(id)) {
                story.addNode(node);
            }
            executeCommand(new GoToNodeCommand(this, node));
        } catch (Exception e) {
            throw NodeNotFoundException.byId(id);
        }
    }

    public void goToStartNode() {
        try {
            if(story.getNodes().isEmpty()){
                story.addNode(new Node(0, "New start node"));
                story.setStartId(0);
            }
            goToNode(story.getStartId());
        } catch (Exception e) {
            throw NodeNotFoundException.missingStartNode(story.getStartId());
        }
    }

    public Node getCurrentNode() {
        return currentNode;
    }

    public Story getStory() {
        return story;
    }

    public void setCurrentNodeText(String text) {
        try {
            executeCommand(new EditNodeTextCommand(currentNode, text));
        } catch (Exception e) {
            throw NodeNotFoundException.failedToSetText("setCurrentNodeText", e);
        }
    }

    public void setAction(int index, int targetId, String label) throws InvalidActionException , FileFormatException {
        try {
            Action action = new Action(label, targetId);
            executeCommand(new ModifyActionCommand(currentNode, index - 1, action));
        } catch (InvalidActionException e) {
            throw InvalidActionException.malformedAction(label);
        }
    }

    public void changeNodeIds(int from, int to, int diff) {
        try {
            executeCommand(new ModifyNodeIdsCommand(story, from, to, diff));
        } catch (NodeNotFoundException e) {
            throw NodeNotFoundException.byId(from);
        }
    }

    private void executeCommand(Command cmd) {
        try {
            historyManager.save(new StoryMemento(story.deepCopy()));
            cmd.execute();
            history.push(cmd);
            redoStack.clear();
        } catch (Exception e) {
            throw CommandExecutionException.historyOperationFailed("executeCommand");
        }
    }

    public void undo() {
        try {
            if (!history.isEmpty()) {
                Command cmd = history.pop();
                redoStack.push(cmd);
    
                if (cmd instanceof GoToNodeCommand goToCmd) {
                    goToCmd.undo();
                } else {
                    story = historyManager.undo();
                    currentNode = story.getNode(currentNode.getId());
                }
            }
        } catch (Exception e) {
            throw CommandExecutionException.failedToUndo();
        }
    }
    

    public void redo() {
        try {
            if (!redoStack.isEmpty()) {
                Command cmd = redoStack.pop();
                historyManager.save(new StoryMemento(story.deepCopy()));
                cmd.execute();
                history.push(cmd);
            }
        } catch (Exception e) {
            throw CommandExecutionException.failedToRedo();
        }
    }

    public void revert(int index) {
        try {
            while (index-- > 0 && !history.isEmpty()) {
                undo();
            }
        } catch (Exception e) {
            throw CommandExecutionException.failedToRevert(index);
        }
    }

    public void showHistory() {
        System.out.println("History:");
        System.out.println("0) Current");
        int i = 1;
        for (Command cmd : history) {
            try {
                System.out.println(i + ") " + cmd.getDescription());
            } catch (Exception e) {
                throw CommandExecutionException.failedToGetHistoryDescription();
            }
            i++;
        }
    }

    public boolean hasNode(int id) {
        try {
            return story.getNode(id) != null;
        } catch (Exception e) {
            throw NodeNotFoundException.byId(id);
        }
    }    

    public void setCurrentNode(Node node) {
        this.currentNode = node;
    }
    
}
