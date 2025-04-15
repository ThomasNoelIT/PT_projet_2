package gamebook;

import gamebook.model.History;
import gamebook.model.StoryNode;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestHistory {

    @Test
    public void testAddAndGetSteps() {
        History history = new History();
        StoryNode node1 = new StoryNode("1", "Début", "Bienvenue", List.of());
        StoryNode node2 = new StoryNode("2", "Suite", "Avancez", List.of());

        history.addStep(node1);
        history.addStep(node2);

        assertEquals(2, history.getPath().size());
        assertEquals("1", history.getPath().get(0).getId());
        assertEquals("2", history.getPath().get(1).getId());
    }

    @Test
    public void testReset() {
        History history = new History();
        StoryNode node = new StoryNode("1", "Début", "Bienvenue", List.of());
        history.addStep(node);
        history.reset();
        assertTrue(history.getPath().isEmpty());
    }

    @Test
    public void testHistoryStartsEmpty() {
        History history = new History();
        assertEquals(0, history.getPath().size());
    }

    @Test
    public void testAddMultipleStepsAndOrder() {
        History history = new History();
        StoryNode node1 = new StoryNode("1", "Start", "First", List.of());
        StoryNode node2 = new StoryNode("2", "Mid", "Second", List.of());
        StoryNode node3 = new StoryNode("3", "End", "Third", List.of());

        history.addStep(node1);
        history.addStep(node2);
        history.addStep(node3);

        List<StoryNode> path = history.getPath();
        assertEquals("1", path.get(0).getId());
        assertEquals("2", path.get(1).getId());
        assertEquals("3", path.get(2).getId());
    }

    @Test
    public void testResetKeepsObjectReusable() {
        History history = new History();
        history.addStep(new StoryNode("1", "Title", "Text", List.of()));
        history.reset();
        assertEquals(0, history.getPath().size());

        history.addStep(new StoryNode("2", "Title2", "Text2", List.of()));
        assertEquals("2", history.getPath().get(0).getId());
    }
}
