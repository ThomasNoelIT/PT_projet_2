package gamebook;

import gamebook.model.Story;
import gamebook.util.FileParser;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class TestFileParser {

    @Test
    public void testParseValidFile() throws IOException {
        // Fichier de test avec une histoire simple
        String filePath = "src/test/resources/test_story.txt";

        Story story = FileParser.parse(filePath);
        assertNotNull(story);
        assertNotNull(story.getStartNode());
        assertFalse(story.getStartNode().getActions().isEmpty());
    }

    @Test
    public void testParseInvalidFile() {
        String invalidPath = "non_existent_file.txt";

        assertThrows(IOException.class, () -> {
            FileParser.parse(invalidPath);
        });
    }

    @Test
    public void testMalformedFileThrowsException() throws IOException {
        String malformedContent = "invalid format\nno id or proper structure";
        Path tempFile = Files.createTempFile("malformed", ".txt");
        Files.writeString(tempFile, malformedContent);

        assertThrows(Exception.class, () -> FileParser.parse(tempFile.toString()));
        Files.delete(tempFile);
    }

    @Test
    public void testFileWithNoActions() throws IOException {
        String content = """
            1
            Title
            Text with no actions
            """;
        Path tempFile = Files.createTempFile("noactions", ".txt");
        Files.writeString(tempFile, content);

        Story story = FileParser.parse(tempFile.toString());
        assertNotNull(story.getNodeById(1));
        assertTrue(story.getNodeById(1).getActions().isEmpty());

        Files.delete(tempFile);
    }
}
