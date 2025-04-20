package gamebook.controller;

import gamebook.mapper.NodeMapper;
import gamebook.model.GameBookEditor;
import gamebook.dto.NodeDTO;


public class GameBookController {
    private final GameBookEditor editor;

    public GameBookController() {
        this.editor = GameBookEditor.getInstance();
    }

    public void loadFile(String path) {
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


