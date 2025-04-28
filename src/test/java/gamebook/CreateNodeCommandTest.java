package gamebook.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import gamebook.model.Story; // Ensure the Story class is imported

class CreateNodeCommandTest {

    private Story story;

    @BeforeEach
    void setUp() {
        story = new Story("Default Title", 0); // Provide appropriate arguments
    }

    @Test
    void testExecute_AddsNodeSuccessfully() {
        CreateNodeCommand command = new CreateNodeCommand(story, 1);

        command.execute();

        Node node = story.getNode(1); // suppose que cette méthode existe
        assertNotNull(node);
        assertEquals(1, node.getId());
    }

    @Test
    void testExecute_NullStory_ThrowsException() {
        CreateNodeCommand command = new CreateNodeCommand(null, 1);

        Exception e = assertThrows(IllegalStateException.class, command::execute);
        assertEquals("Story cannot be null.", e.getMessage());
    }

    @Test
    void testExecute_DuplicateNode_ThrowsRuntimeException() {
        story.addNode(new Node(1, "Existing node")); // préajout

        CreateNodeCommand command = new CreateNodeCommand(story, 1);

        RuntimeException e = assertThrows(RuntimeException.class, command::execute);
        assertTrue(e.getMessage().contains("Failed to create node"));
        assertTrue(e.getCause() instanceof IllegalArgumentException);
    }

    @Test
    void testRedo_CallsExecuteAgain() {
        CreateNodeCommand command = new CreateNodeCommand(story, 2);

        command.execute();
        // On supprime le node manuellement pour simuler un undo
        story.removeNode(2); // suppose que cette méthode existe

        assertNull(story.getNode(2));

        command.redo();
        assertNotNull(story.getNode(2));
    }

    @Test
    void testGetDescription() {
        CreateNodeCommand command = new CreateNodeCommand(story, 3);
        assertEquals("Create node 3", command.getDescription());
    }
}
