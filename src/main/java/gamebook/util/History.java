package gamebook.util;

import gamebook.model.Node;
import gamebook.model.Action;

import java.util.ArrayList;
import java.util.List;

public class History {

    private List<Node> visitedNodes;
    private List<Action> choices;

    public History() {
        this.visitedNodes = new ArrayList<>();
        this.choices = new ArrayList<>();
    }

    public void recordStep(Node node, Action action) {
        visitedNodes.add(node);
        if (action != null) {
            choices.add(action);
        }
    }

    public void recordNodeOnly(Node node) {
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

