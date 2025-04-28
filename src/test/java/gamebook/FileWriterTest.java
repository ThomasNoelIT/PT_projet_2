
package gamebook;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import gamebook.error.FileFormatException;
import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;
import gamebook.util.FileWriter;
import gamebook.util.History;

public class FileWriterTest {

    private File createTempFile() throws IOException {
        File tempFile = File.createTempFile("test_story", ".txt");
        tempFile.deleteOnExit();
        return tempFile;
    }

    @Test
    public void testSaveStoryToFile_basicStory() throws IOException, FileFormatException {
        // Création du noeud
        Node node1 = new Node(1, "You wake up in a dark room.");
        node1.setChoices(List.of(new Action("Look around", 2)));

        Node node2 = new Node(2, "You see a door.");
        node2.setChoices(List.of());

        // Création de la story
        Map<Integer, Node> nodes = new HashMap<>();
        nodes.put(1, node1);
        nodes.put(2, node2);

        Story story = new Story("My Adventure", 1);
        story.setNodes(nodes);

        File tempFile = createTempFile();

        // Appel de la méthode à tester
        FileWriter.saveStoryToFile(story, tempFile.getAbsolutePath());

        // Vérification du contenu écrit
        String written = new String(java.nio.file.Files.readAllBytes(tempFile.toPath()));

        assertTrue(written.contains(":: StoryTitle"));
        assertTrue(written.contains("My Adventure"));
        assertTrue(written.contains(":: StoryData"));
        assertTrue(written.contains("\"start\": 1"));
        assertTrue(written.contains(":: 1"));
        assertTrue(written.contains("You wake up in a dark room."));
        assertTrue(written.contains("[[Look around->2]]"));
        assertTrue(written.contains(":: 2"));
        assertTrue(written.contains("You see a door."));
    }

    @Test
    public void testSaveStory_multilineText() throws IOException, FileFormatException {
        Node node = new Node(1, "Line 1\nLine 2\nLine 3");
        node.setChoices(Collections.emptyList());

        Story story = new Story("Multiline", 1);
        story.setNodes(Map.of(1, node));

        File tempFile = createTempFile();
        FileWriter.saveStoryToFile(story, tempFile.getAbsolutePath());

        String written = Files.readString(tempFile.toPath());
        assertTrue(written.contains("Line 1"));
        assertTrue(written.contains("Line 2"));
        assertTrue(written.contains("Line 3"));
    }

    @Test
    public void testSaveStory_nullOrEmptyActions() throws IOException , FileFormatException{
        Node node = new Node(1, "Alone in the dark.");
        node.setChoices(null); // pas de choix

        Story story = new Story("No Actions", 1);
        story.setNodes(Map.of(1, node));

        File tempFile = createTempFile();
        FileWriter.saveStoryToFile(story, tempFile.getAbsolutePath());

        String written = Files.readString(tempFile.toPath());
        assertTrue(written.contains("Alone in the dark."));
        assertFalse(written.contains("[[")); // aucune action donc pas de lien
    }

    @Test
    public void testSaveHistoryToFile_basicHistory() throws IOException , FileFormatException{
        Node node1 = new Node(1, "Début de l'aventure.");
        Node node2 = new Node(2, "Fin tragique.");
        Action choice = new Action("Avancer", 2);

        History history = new History();
        history.setVisitedNodes(List.of(node1, node2));
        history.setChoices(List.of(choice));

        File tempFile = createTempFile();
        FileWriter.saveHistoryToFile(history, tempFile.getAbsolutePath());

        String written = Files.readString(tempFile.toPath());
        assertTrue(written.contains("Début de l'aventure."));
        assertTrue(written.contains("Fin tragique."));
        assertTrue(written.contains(">> Choix : Avancer"));
        assertTrue(written.contains(">> Fin de la partie"));
    }

    @Test
    public void testSaveStory_invalidPath() throws IOException {
        Story story = new Story("Titre", 1);
        story.setNodes(Map.of());
    
        assertDoesNotThrow(() -> FileWriter.saveStoryToFile(story));
    }
    

    @Test
    public void testSaveStory_emptyTitle() {
        Node node = new Node(1, "Test node");
        node.setChoices(Collections.emptyList());

        Story story = new Story("", 1);
        story.setNodes(Map.of(1, node));

        assertThrows(FileFormatException.class, () -> {
            FileWriter.saveStoryToFile(story, "valid_path.txt");
        });
    }


    @Test
    public void testSaveStory_unicodeSupport() throws IOException , FileFormatException{
        Node node = new Node(1, "Il fait ☀️ aujourd’hui !");
        node.setChoices(List.of(new Action("Sortir", 2)));
    
        Story story = new Story("Aventure Étrange", 1);
        story.setNodes(Map.of(1, node));
    
        File tempFile = createTempFile();
        FileWriter.saveStoryToFile(story, tempFile.getAbsolutePath());
    
        String written = Files.readString(tempFile.toPath());
        assertTrue(written.contains("☀️"));
        assertTrue(written.contains("Aventure Étrange"));
    }
    

}
