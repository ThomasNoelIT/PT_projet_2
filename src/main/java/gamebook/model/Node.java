package gamebook.model;

import java.util.ArrayList;
import java.util.List;

import gamebook.error.FileFormatException;
import gamebook.error.InvalidActionException;

public class Node {
    private int id;
    private String text;
    private List<Action> choices; // Liste des choix disponibles dans ce noeud

    public Node(int id, String text) {
        this.id = id;
        this.text = text;
        this.choices = new ArrayList<>();
    }

    // Getters et setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<Action> getChoices() {
        return choices;
    }

    public void setChoices(List<Action> choices) throws InvalidActionException {
        if (choices == null) {
            throw InvalidActionException.failedToAddAction(this.id, new NullPointerException("Choices list is null"));
        }
        this.choices = choices;
    }

    public void addAction(Action action) throws InvalidActionException {
        if (action == null) {
            throw InvalidActionException.failedToAddAction(this.id, new NullPointerException("Action is null"));
        }
        for (Action existingAction : choices) {
            if (existingAction.getText().equals(action.getText()) && existingAction.getTargetId() == action.getTargetId()) {
                throw InvalidActionException.duplicateAction(action.getText(), action.getTargetId());
            }
        }
        choices.add(action);
    }

    public void updateAction(int index, Action newAction) throws InvalidActionException {
        if (newAction == null) {
            throw InvalidActionException.failedToUpdateAction(this.id, index, new NullPointerException("New action is null"));
        }
        if (index < 0 || index >= choices.size()) {
            throw InvalidActionException.invalidActionIndex(index, this.id);
        }
        choices.set(index, newAction);
    }

    public Action getAction(int index) throws InvalidActionException {
        if (index < 0 || index >= choices.size()) {
            throw InvalidActionException.invalidActionIndex(index, this.id);
        }
        return choices.get(index);
    }

    public void removeAction(int index) throws InvalidActionException {
        if (index < 0 || index >= choices.size()) {
            throw InvalidActionException.invalidActionIndex(index, this.id);
        }
        choices.remove(index);
    }

    public String toFileFormat() throws FileFormatException {
        try {
            StringBuilder builder = new StringBuilder();
            builder.append(":: ").append(id).append("\n");
            builder.append(text).append("\n");
            if (choices.isEmpty()) {
                throw FileFormatException.missingActionTarget("No actions found for node ID " + id);
            }
            for (Action action : choices) {
                if (action.getText() == null || action.getTargetId() <= 0) {
                    throw FileFormatException.malformedAction(action.getText());
                }
                builder.append("[[").append(action.getText())
                       .append("->").append(action.getTargetId())
                       .append("]]\n");
            }
            return builder.toString();
        } catch (FileFormatException e) {
            throw FileFormatException.standardThrowabelException(e);
        }
    }

    public Node deepCopy() {
        try {
            Node copiedNode = new Node(this.id, this.text);
            List<Action> copiedChoices = new ArrayList<>();
            for (Action action : this.choices) {
                copiedChoices.add(action.deepCopy());
            }
            copiedNode.setChoices(copiedChoices);
            return copiedNode;
        } catch (FileFormatException | InvalidActionException e) {
            System.err.println("Failed to deep copy Node: " + e.getMessage());
            return null;
        }
    }
}
