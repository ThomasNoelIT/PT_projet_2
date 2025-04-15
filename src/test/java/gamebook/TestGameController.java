package gamebook;

import gamebook.controller.GameController;
import gamebook.model.Story;
import gamebook.model.StoryNode;
import gamebook.util.FileParser;
import gamebook.view.ConsoleView;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestGameController {

    static class MockView extends ConsoleView {
        private int choice = 0;

        public MockView() {
            super(null);
        }

        @Override
        public int getUserChoice(int numberOfChoices) {
            return choice;
        }

        public void setChoice(int c) {
            choice = c;
        }
    }

    @Test
    public void testGameStartAndFinish() throws IOException {
        Story story = FileParser.parse("src/test/resources/test_story.txt");
        MockView view = new MockView();
        GameController controller = new GameController(story, view);

        // Just verify no exceptions and game can start
        assertDoesNotThrow(() -> controller.play());
    }

    @Test
    public void testGameEndsImmediatelyWhenNoActions() {
        StoryNode node = new StoryNode("1", "Start", "The end.", new ArrayList<>());
        Story story = new Story(List.of(node), "1");

        ConsoleView view = mock(ConsoleView.class);
        GameController controller = new GameController(story, view);

        controller.start();

        verify(view).displayText("The end.");
        verify(view).displayText("Fin de l'aventure !");
    }

    @Test
    public void testInvalidChoiceHandledGracefully() {
        StoryNode endNode = new StoryNode("2", "End", "You've arrived.", new ArrayList<>());
        Action action = new Action("Go", "2");
        StoryNode startNode = new StoryNode("1", "Start", "Choose.", List.of(action));
        Story story = new Story(List.of(startNode, endNode), "1");

        ConsoleView view = mock(ConsoleView.class);
        when(view.getUserChoice(1)).thenReturn(99, 0); // simulate bad then valid input

        GameController controller = new GameController(story, view);
        controller.start();

        verify(view, atLeastOnce()).displayChoices(startNode.getActions());
        verify(view, times(1)).displayText(endNode.getText());
    }
}
