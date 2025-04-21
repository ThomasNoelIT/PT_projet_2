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
        try {
            if (node == null) {
                throw new InvalidHistoryException("Le nœud ne peut pas être null.");
            }
            visitedNodes.add(node);

            if (action != null) {
                choices.add(action);
            }

        } catch (InvalidHistoryException e) {
            System.err.println("Erreur lors de l'enregistrement de l'étape : " + e.getMessage());
        }
    }

    public void recordNodeOnly(Node node) {
        try {
            if (node == null) {
                throw new InvalidHistoryException("Le nœud ne peut pas être null.");
            }
            visitedNodes.add(node);
        } catch (InvalidHistoryException e) {
            System.err.println("Erreur lors de l'enregistrement du nœud : " + e.getMessage());
        }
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
        try {
            if (visitedNodes == null) {
                throw new InvalidHistoryException("La liste des nœuds visités ne peut pas être null.");
            }
            this.visitedNodes.clear();
            this.visitedNodes.addAll(visitedNodes);
        } catch (InvalidHistoryException e) {
            System.err.println("Erreur lors du paramétrage des nœuds visités : " + e.getMessage());
        }
    }

    public void setChoices(List<Action> choices) {
        try {
            if (choices == null) {
                throw new InvalidHistoryException("La liste des choix ne peut pas être null.");
            }
            this.choices.clear();
            this.choices.addAll(choices);
        } catch (InvalidHistoryException e) {
            System.err.println("Erreur lors du paramétrage des choix : " + e.getMessage());
        }
    }
}
