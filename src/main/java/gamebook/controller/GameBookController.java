package gamebook.controller;

import gamebook.dto.NodeDTO;
import gamebook.error.ControlleurError;
import gamebook.mapper.NodeMapper;
import gamebook.model.GameBookEditor;

public class GameBookController {
    private final GameBookEditor editor;

    public GameBookController() {
        this.editor = GameBookEditor.getInstance();
    }

    public void loadFile(String path) {
        if (path == null || path.isEmpty()) {
            throw ControlleurError.nullOrEmptyFilePath();
        }
        try {
            editor.openFile(path);
        } catch (Exception e) {
            throw ControlleurError.errorLoadingFile(e);
        }
    }

    public NodeDTO getCurrentNode() {
        if (editor.getCurrentNode() == null) {
            throw ControlleurError.noCurrentNode();
        }
        try {
            return NodeMapper.toDTO(editor.getCurrentNode());
        } catch (Exception e) {
            throw ControlleurError.errorGettingCurrentNode(e);
        }
    }

    public void setCurrentNodeText(String text) {
        if (text == null || text.isEmpty()) {
            throw ControlleurError.nullOrEmptyText();
        }
        try {
            editor.setCurrentNodeText(text);
        } catch (Exception e) {
            throw ControlleurError.errorSettingNodeText(e);
        }
    }

    public void setAction(int index, int targetId, String label) {
        if (label == null || label.isEmpty()) {
            throw ControlleurError.nullOrEmptyActionLabel();
        }
        try {
            editor.setAction(index, targetId, label);
        } catch (Exception e) {
            throw ControlleurError.errorSettingAction(e);
        }
    }

    public void goToNode(int id) {
        if (!editor.hasNode(id)) {
            throw ControlleurError.nodeDoesNotExist(id);
        }
        try {
            editor.goToNode(id);
        } catch (Exception e) {
            throw ControlleurError.errorNavigatingToNode(e);
        }
    }

    public void save(String path) {
        if (path == null || path.isEmpty()) {
            throw ControlleurError.nullOrEmptyFilePath();
        }
        try {
            editor.save(path);
        } catch (Exception e) {
            throw ControlleurError.errorSavingFile(e);
        }
    }

    public void undo() {
        try {
            editor.undo();
        } catch (Exception e) {
            throw ControlleurError.errorUndoingAction(e);
        }
    }

    public void redo() {
        try {
            editor.redo();
        } catch (Exception e) {
            throw ControlleurError.errorRedoingAction(e);
        }
    }

    public void showHistory() {
        try {
            editor.showHistory();
        } catch (Exception e) {
            throw ControlleurError.errorShowingHistory(e);
        }
    }

    public void revert(int index) {
        GameBookEditor.getInstance().revert(index);
    }
    
    public void changeNodeIds(int from, int to, int diff) {
        GameBookEditor.getInstance().changeNodeIds(from, to, diff);
    }
    
}
