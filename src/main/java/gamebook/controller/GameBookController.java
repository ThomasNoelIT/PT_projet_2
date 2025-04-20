package gamebook.controller;

import java.util.HashMap;
import java.util.Map;

import gamebook.model.*;

public class GameBookController {
    private final GameBookEditor editor;

    public GameBookController() {
        this.editor = GameBookEditor.getInstance();
    }

    public void loadFile(String path) {
        editor.openFile(path);
    }

    public Map getCurrentNode() {
        Map<String, Object> object = new HashMap<>();
        object.put("Choices", editor.getCurrentNode().getChoices());
        object.put("Id", editor.getCurrentNode().getId());
        object.put("Text", editor.getCurrentNode().getText());
        return object;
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

    public void save(String path) {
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
}


