// File: gamebook/util/History.java
package gamebook.util;

import java.util.ArrayList;
import java.util.List;

import gamebook.error.InvalidHistoryException;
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
            throw InvalidHistoryException.nullNodeRecorded();
        }
        visitedNodes.add(node);

        if (action != null) {
            choices.add(action);
        }
    }

    public void recordNodeOnly(Node node) {
        if (node == null) {
            throw InvalidHistoryException.nullNodeWithoutAction();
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

    public void setVisitedNodes(List<Node> visitedNodes) {
        if (visitedNodes == null) {
            throw InvalidHistoryException.nullVisitedNodesList();
        }
    
        for (Node node : visitedNodes) {
            if (node == null) {
                throw InvalidHistoryException.nullNodeInVisitedList();
            }
        }
    
        this.visitedNodes.clear();
        this.visitedNodes.addAll(visitedNodes);
    }

    public void setChoices(List<Action> choices) {
        if (choices == null) {
            throw new NullPointerException("Choices list cannot be null.");
        }
    
        for (Action action : choices) {
            if (action == null) {
                throw InvalidHistoryException.nullActionInChoicesList();            
            }
        }
    
        this.choices.clear();
        this.choices.addAll(choices);
    }


    public void checkConsistency() {
        if (visitedNodes.size() != choices.size()) {
            throw InvalidHistoryException.inconsistentHistory();
        }
    }
}


    
