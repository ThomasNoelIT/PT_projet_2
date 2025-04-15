package gamebook.util;

import gamebook.model.StoryNode;
import gamebook.model.Action;

import java.util.ArrayList;
import java.util.List;

public class History {

    private List<StoryNode> visitedNodes;
    private List<Action> choices;

    public History() {
        this.visitedNodes = new ArrayList<>();
        this.choices = new ArrayList<>();
    }

    public void recordStep(StoryNode node, Action action) {
        visitedNodes.add(node);
        if (action != null) {
            choices.add(action);
        }
    }

    public void recordNodeOnly(StoryNode node) {
        visitedNodes.add(node);
    }

    public List<StoryNode> getVisitedNodes() {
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

