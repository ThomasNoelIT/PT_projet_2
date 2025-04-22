
package gamebook;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import gamebook.error.FileFormatException;
import gamebook.error.InvalidHistoryException;
import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.util.History;

public class HistoryTest {

    @Test
    public void testInitialHistoryIsEmpty() {
        History history = new History();
        assertTrue(history.isEmpty());
        assertTrue(history.getVisitedNodes().isEmpty());
        assertTrue(history.getChoices().isEmpty());
    }

    @Test
    public void testRecordStep_withAction() {
        History history = new History();
        Node node = new Node(1, "Start");
        Action action = new Action("Go", 2);

        history.recordStep(node, action);

        assertFalse(history.isEmpty());
        assertEquals(1, history.getVisitedNodes().size());
        assertEquals(1, history.getChoices().size());
        assertEquals(node, history.getVisitedNodes().get(0));
        assertEquals(action, history.getChoices().get(0));
    }

    @Test
    public void testRecordStep_withoutAction() {
        History history = new History();
        Node node = new Node(1, "Alone");

        history.recordStep(node, null);

        assertFalse(history.isEmpty());
        assertEquals(1, history.getVisitedNodes().size());
        assertEquals(0, history.getChoices().size());
    }

    @Test
    public void testRecordNodeOnly() {
        History history = new History();
        Node node = new Node(1, "Just a node");

        history.recordNodeOnly(node);

        assertFalse(history.isEmpty());
        assertEquals(1, history.getVisitedNodes().size());
        assertEquals(0, history.getChoices().size());
    }

    @Test
    public void testClearHistory() {
        History history = new History();
        history.recordStep(new Node(1, "N1"), new Action("A1", 2));
        history.recordNodeOnly(new Node(2, "N2"));

        history.clear();

        assertTrue(history.isEmpty());
        assertTrue(history.getVisitedNodes().isEmpty());
        assertTrue(history.getChoices().isEmpty());
    }

    @Test
    public void testSetVisitedNodesAndChoices() {
        History history = new History();

        Node n1 = new Node(1, "Node 1");
        Node n2 = new Node(2, "Node 2");
        Action a1 = new Action("Go to 2", 2);

        history.setVisitedNodes(List.of(n1, n2));
        history.setChoices(List.of(a1));

        assertEquals(2, history.getVisitedNodes().size());
        assertEquals(n1, history.getVisitedNodes().get(0));
        assertEquals(n2, history.getVisitedNodes().get(1));
        assertEquals(1, history.getChoices().size());
        assertEquals(a1, history.getChoices().get(0));
    }

    @Test
    public void testSetEmptyLists() {
        History history = new History();

        history.setVisitedNodes(List.of());
        history.setChoices(List.of());

        assertTrue(history.getVisitedNodes().isEmpty());
        assertTrue(history.getChoices().isEmpty());
    }

    @Test
    public void testImmutabilityOfReturnedLists() {
        History history = new History();
        history.recordStep(new Node(1, "test"), new Action("jump", 2));

        // Teste que ce sont les mêmes objets que dans la liste, pas des copies, mais modifiables
        List<Node> nodes = history.getVisitedNodes();
        history.getChoices();


        nodes.add(new Node(99, "Injected")); // devrait modifier l'objet original (pas copie défensive)

        assertEquals(2, history.getVisitedNodes().size()); // on accepte ce comportement
    }

    @Test
    public void testMultipleStepsWithActionsAndNodes() {
        History history = new History();

        Node n1 = new Node(1, "Start");
        Node n2 = new Node(2, "Middle");
        Node n3 = new Node(3, "End");

        Action a1 = new Action("To Middle", 2);
        Action a2 = new Action("To End", 3);

        history.recordStep(n1, a1);
        history.recordStep(n2, a2);
        history.recordNodeOnly(n3);

        assertEquals(3, history.getVisitedNodes().size());
        assertEquals(2, history.getChoices().size());

        assertEquals(n1, history.getVisitedNodes().get(0));
        assertEquals(n2, history.getVisitedNodes().get(1));
        assertEquals(n3, history.getVisitedNodes().get(2));

        assertEquals(a1, history.getChoices().get(0));
        assertEquals(a2, history.getChoices().get(1));
    }

    @Test
    public void testSetVisitedNodesReplacesPreviousOnes() {
        History history = new History();
        history.recordNodeOnly(new Node(1, "Old"));

        Node newNode = new Node(99, "NewNode");
        history.setVisitedNodes(List.of(newNode));

        assertEquals(1, history.getVisitedNodes().size());
        assertEquals(newNode, history.getVisitedNodes().get(0));
    }

    @Test
    public void testSetChoicesReplacesPreviousOnes() {
        History history = new History();
        history.recordStep(new Node(1, "N1"), new Action("Old", 2));

        Action newAction = new Action("New", 99);
        history.setChoices(List.of(newAction));

        assertEquals(1, history.getChoices().size());
        assertEquals(newAction, history.getChoices().get(0));
    }

    @Test
    public void testRecordStepNullMultipleTimes() {
        History history = new History();

        Node n1 = new Node(1, "N1");
        Node n2 = new Node(2, "N2");

        history.recordStep(n1, null);
        history.recordStep(n2, null);

        assertEquals(2, history.getVisitedNodes().size());
        assertEquals(0, history.getChoices().size());
    }

    @Test
    public void testGetVisitedNodesReturnsReferenceNotCopy() {
        History history = new History();
        Node node = new Node(1, "Real");

        history.recordNodeOnly(node);
        List<Node> visited = history.getVisitedNodes();
        visited.clear();  // on modifie la liste obtenue

        assertEquals(0, history.getVisitedNodes().size()); // l’original est aussi modifié
    }

    @Test
    public void testGetChoicesReturnsReferenceNotCopy() {
        History history = new History();
        Action action = new Action("Try", 2);
        history.recordStep(new Node(1, "Ok"), action);

        List<Action> actions = history.getChoices();
        actions.clear();  // on modifie la liste obtenue

        assertEquals(0, history.getChoices().size()); // la liste originale est aussi modifiée
    }

    @Test
    public void testClearAfterSetters() {
        History history = new History();

        Node node = new Node(1, "node");
        Action action = new Action("go", 1);

        history.setVisitedNodes(List.of(node));
        history.setChoices(List.of(action));
        history.clear();

        assertTrue(history.isEmpty());
        assertEquals(0, history.getVisitedNodes().size());
        assertEquals(0, history.getChoices().size());
    }

    @Test
    public void testSetVisitedNodesWithNullInside() {
        History history = new History();
        List<Node> nodes = new ArrayList<>();
        nodes.add(null);

        assertThrows(InvalidHistoryException.class, () -> {
            history.setVisitedNodes(nodes);
        });
    }

    @Test
    public void testSetVisitedNodesNullList() {
        History history = new History();
        assertThrows(InvalidHistoryException.class, () -> history.setVisitedNodes(null));
    }
    @Test
    public void testVisitedNodesAlwaysAtLeastChoicesSize() {
        History history = new History();

        history.recordStep(new Node(1, "A"), new Action("X", 2));
        history.recordNodeOnly(new Node(2, "B"));
        history.recordStep(new Node(3, "C"), null);

        assertTrue(history.getVisitedNodes().size() >= history.getChoices().size());
    }

    @Test
    public void testSetThenRecordStep() {
        History history = new History();

        history.setVisitedNodes(List.of(new Node(1, "Old")));
        history.setChoices(List.of(new Action("OldAction", 2)));

        Node newNode = new Node(2, "New");
        Action newAction = new Action("NewAction", 3);

        history.recordStep(newNode, newAction);

        assertEquals(2, history.getVisitedNodes().size());
        assertEquals(2, history.getChoices().size());
        assertEquals(newNode, history.getVisitedNodes().get(1));
        assertEquals(newAction, history.getChoices().get(1));
    }

    @Test
    public void testRecordManySteps() {
        History history = new History();

        for (int i = 0; i < 1000; i++) {
            Node node = new Node(i, "Node " + i);
            Action action = new Action("Action " + i, i + 1);
            history.recordStep(node, action);
        }

        assertEquals(1000, history.getVisitedNodes().size());
        assertEquals(1000, history.getChoices().size());
    }
}
