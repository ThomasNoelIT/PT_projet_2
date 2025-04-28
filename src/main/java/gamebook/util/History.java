package gamebook.util;

import java.util.ArrayList;
import java.util.List;

import gamebook.model.Action;
import gamebook.model.Node;

import gamebook.error.*;

public class History {

    private final List<Node> visitedNodes;
    private final List<Action> choices;

    public History() {
        this.visitedNodes = new ArrayList<>();
        this.choices = new ArrayList<>();
    }

    public void recordStep(Node node, Action action) throws NodeNotFoundException {
        if (node == null) {
            throw NodeNotFoundException.nullReference();
        }
        visitedNodes.add(node);

        if (action != null) {
            choices.add(action);
        } else {
            throw InvalidHistoryException.nullNodeWithoutAction();
        }
    }

    public void recordNodeOnly(Node node) {
        if (node == null) {
            throw InvalidHistoryException.nullNodeRecorded();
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
            throw InvalidHistoryException.listVisitedNodesNull();
        }
    
        for (Node node : visitedNodes) {
            if (node == null) {
                throw InvalidHistoryException.nullVisitedNodesList();
            }
        }
    
        this.visitedNodes.clear();
        this.visitedNodes.addAll(visitedNodes);
    }

    public void setChoices(List<Action> choices) {
        if (choices == null) {
            throw InvalidHistoryException.nullActionInChoicesList();
        }
    
        for (Action action : choices) {
            if (action == null) {
                throw InvalidHistoryException.actionInChoicesListNull();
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
