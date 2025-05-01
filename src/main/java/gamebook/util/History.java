package gamebook.util;

import java.util.ArrayList;
import java.util.List;

import gamebook.model.Action;
import gamebook.model.Node;

public class History {

    private final List<Node> visitedNodes;
    private final List<Action> choices;

    public History() {
        this.visitedNodes = new ArrayList<>();
        this.choices = new ArrayList<>();
    }

    public void recordStep(Node node, Action action) {
        if (node == null) {
            throw new IllegalArgumentException("Node cannot be null");
        }
        visitedNodes.add(node);
        if (action != null) {
            choices.add(action);
        }
    }
    
    public void recordNodeOnly(Node node) {
        if (node == null) {
            throw new IllegalArgumentException("Node cannot be null");
        }
        visitedNodes.add(node);
    }
    

    public List<Node> getVisitedNodes() {
        return visitedNodes;
    }

    public List<Action> getChoices() {
        return choices;
    }

    public void clear() {
        visitedNodes.clear();
        choices.clear();
    }

    public boolean isEmpty() {
        return visitedNodes.isEmpty();
    }
}

