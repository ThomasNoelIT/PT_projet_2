package gamebook.controller;

import java.io.IOException;

import gamebook.dto.NodeDTO;
import gamebook.exception.InvalidDataFormatException;
import gamebook.mapper.NodeMapper;
import gamebook.model.GameBookEditor;


public class GameBookController {
    private final GameBookEditor editor;

    public GameBookController() {
        this.editor = GameBookEditor.getInstance();
    }

    public void loadFile(String path) throws InvalidDataFormatException{
        editor.openFile(path);
    }

    public NodeDTO getCurrentNode() {
        if (editor.getCurrentNode() == null) return null;
        return NodeMapper.toDTO(editor.getCurrentNode());
    }

    public void setCurrentNodeText(String text) {
        editor.setCurrentNodeText(text);
    }

    public void setAction(int index, int targetId, String label) {
        editor.setAction(index, targetId, label);
    }

    public void goToNode(int id) {
        editor.goToNode(id);
    }

    public void save(String path) throws IOException {
        editor.save(path);
    }

    public void undo() {
        editor.undo();
    }

    public void redo() {
        editor.redo();
    }

    public void showHistory() {
        editor.showHistory();
    }
    public void revert(int index) {
        GameBookEditor.getInstance().revert(index);
    }
    public void changeNodeIds(int from, int to, int diff) {
        editor.changeNodeIds(from, to, diff);
    }

    public String getStoryTitle() {
        return editor.getStory().getTitle();
    }
    
    public int getStartNodeId() {
        return editor.getStory().getStartId();
    }
    
    
}


