
package gamebook;

import java.util.List;
import java.util.Map;
import gamebook.error.FileFormatException;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

public class StoryTest {

    @Test
    public void testConstructorAndGetters() {
        Story story = new Story("Adventure", 1);
        assertEquals("Adventure", story.getTitle());
        assertEquals(1, story.getStartId());
        assertTrue(story.getNodes().isEmpty());
    }

    @Test
    public void testSetters() {
        Story story = new Story("Init", 0);
        story.setTitle("Updated");
        story.setStartId(5);
        story.setFilePath("/path/to/file.txt");

        assertEquals("Updated", story.getTitle());
        assertEquals(5, story.getStartId());
        assertEquals("/path/to/file.txt", story.getFilePath());
    }

    @Test
    public void testAddAndGetNode() {
        Story story = new Story("Quest", 1);
        Node node = new Node(42, "The answer");
        story.addNode(node);

        assertTrue(story.hasNode(42));
        assertEquals(node, story.getNode(42));
    }

    @Test
    public void testRemoveNode() {
        Story story = new Story("Quest", 1);
        Node node = new Node(99, "To be removed");
        story.addNode(node);

        story.removeNode(99);
        assertFalse(story.hasNode(99));
        assertNull(story.getNode(99));
    }

    @Test
    public void testSetNodes() {
        Story story = new Story("Multi", 0);
        Node n1 = new Node(1, "First");
        Node n2 = new Node(2, "Second");

        story.setNodes(Map.of(1, n1, 2, n2));

        assertEquals(2, story.getNodes().size());
        assertEquals(n1, story.getNode(1));
        assertEquals(n2, story.getNode(2));
    }

    @Test
    public void testDeepCopyIndependence() throws FileFormatException {
        Story original = new Story("Clone Me", 1);
        original.setFilePath("original/path.txt");

        Node node = new Node(1, "Hello");
        node.setChoices(List.of(new Action("Go", 2)));
        original.addNode(node);

        Story copy = original.deepCopy();

        // Vérifie que ce sont deux objets différents
        assertNotSame(original, copy);
        assertEquals(original.getTitle(), copy.getTitle());
        assertEquals(original.getStartId(), copy.getStartId());
        assertEquals(original.getFilePath(), copy.getFilePath());

        Node originalNode = original.getNode(1);
        Node copiedNode = copy.getNode(1);

        assertNotSame(originalNode, copiedNode);
        assertEquals(originalNode.getText(), copiedNode.getText());

        // Modifie le nœud original
        originalNode.setText("Changed");
        assertNotEquals(originalNode.getText(), copiedNode.getText());
    }

    @Test
    public void testToFileFormatOutput() throws FileFormatException{
        Story story = new Story("TestStory", 1);
        Node n1 = new Node(1, "You wake up.");
        n1.setChoices(List.of(new Action("Open door", 2), new Action("Go back to sleep", 3)));
        story.addNode(n1);

        Node n2 = new Node(2, "The hallway is empty.");
        story.addNode(n2);

        String output = story.toFileFormat();

        assertTrue(output.contains(":: StoryTitle\nTestStory"));
        assertTrue(output.contains(":: StoryData\n{ \"start\": 1 }"));
        assertTrue(output.contains(":: 1"));
        assertTrue(output.contains("You wake up."));
        assertTrue(output.contains("[[Open door->2]]"));
        assertTrue(output.contains("[[Go back to sleep->3]]"));
        assertTrue(output.contains(":: 2"));
        assertTrue(output.contains("The hallway is empty."));
    }

    @Test
    public void testDeepCopyActionIndependence() throws FileFormatException {
        Story story = new Story("Clone with actions", 1);
        Node node = new Node(1, "Start");
        Action action = new Action("Proceed", 2);
        node.setChoices(List.of(action));
        story.addNode(node);

        Story copy = story.deepCopy();
        Node copiedNode = copy.getNode(1);

        assertNotSame(node.getChoices().get(0), copiedNode.getChoices().get(0));
        assertEquals("Proceed", copiedNode.getChoices().get(0).getText());
    }

    @Test
    public void testToFileFormatWithMultilineText() {
        Story story = new Story("Multiline", 1);
        Node node = new Node(1, "Line one.\nLine two.");
        story.addNode(node);

        String output = story.toFileFormat();
        assertTrue(output.contains("Line one."));
        assertTrue(output.contains("Line two."));
    }

    @Test
    public void testRemoveNonExistentNode() {
        Story story = new Story("SafeRemove", 1);
        assertDoesNotThrow(() -> story.removeNode(999));
        assertFalse(story.hasNode(999));
    }

    @Test
    public void testGetNonExistentNodeReturnsNull() {
        Story story = new Story("Empty", 1);
        assertNull(story.getNode(999));
    }

    @Test
    public void testPrintStoryDoesNotThrow() throws FileFormatException{
        Story story = new Story("PrintTest", 1);
        Node node = new Node(1, "Start node");
        node.setChoices(List.of(new Action("Next", 2)));
        story.addNode(node);

        assertDoesNotThrow(() -> story.printStory());
    }

    @Test
    public void testToFileFormatEmptyNode() {
        Story story = new Story("EmptyTest", 0);
        Node emptyNode = new Node(0, "");
        story.addNode(emptyNode);

        String output = story.toFileFormat();

        assertTrue(output.contains(":: 0\n\n"));
    }

    @Test
    public void testDeepCopyActionIndependence2() throws FileFormatException{
        Story story = new Story("Act", 0);
        Node node = new Node(1, "Start");
        Action a = new Action("Go", 2);
        node.setChoices(List.of(a));
        story.addNode(node);

        Story copy = story.deepCopy();
        Node copyNode = copy.getNode(1);

        // On modifie l'action dans l'original
        node.getChoices().get(0).setText("Stay");

        // On vérifie que cela n'a pas affecté la copie
        assertNotEquals(node.getChoices().get(0).getText(), copyNode.getChoices().get(0).getText());
    }

    @Test
    public void testHasNode() {
        Story story = new Story("Checker", 1);
        Node n = new Node(123, "A lonely node");
        story.addNode(n);

        assertTrue(story.hasNode(123));
        assertFalse(story.hasNode(999));
    }

    @Test
    public void testFilePathDefaultIsNull() {
        Story story = new Story("NoPathStory", 1);
        assertNull(story.getFilePath(), "Default filePath should be null");
    }

    @Test
    public void testFilePathSetToNull() {
        Story story = new Story("NullPathStory", 1);
        story.setFilePath(null);
        assertNull(story.getFilePath());
    }

    @Test
    public void testFilePathOverwrite() {
        Story story = new Story("OverwritePath", 1);
        story.setFilePath("/first/path.txt");
        story.setFilePath("/second/path.txt");

        assertEquals("/second/path.txt", story.getFilePath());
    }

    @Test
    public void testFilePathCopiedInDeepCopy() {
        Story original = new Story("CopyPath", 1);
        original.setFilePath("/some/path/story.txt");
        Story copy = original.deepCopy();

        assertEquals("/some/path/story.txt", copy.getFilePath());
        assertNotSame(original, copy);
    }

}
