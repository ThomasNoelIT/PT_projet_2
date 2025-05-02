package gamebook.util;

import java.util.ArrayList;
import java.util.List;

import gamebook.model.Action;
import gamebook.model.Node;

/**
 * The History class is designed to maintain a record of visited nodes and the associated actions
 * taken in a navigational or decision-making context. This utility serves as a way to track and
 * manage the historical progression of a sequence of choices and states.
 *
 * Functionality:
 * - Records a step by associating a node and an action.
 * - Tracks nodes visited without associating actions.
 * - Provides access to the list of visited nodes and actions.
 * - Allows clearing of the entire history.
 * - Verifies if the history is empty.
 */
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

