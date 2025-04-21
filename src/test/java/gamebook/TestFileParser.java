package gamebook;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;
import gamebook.util.FileParser;

public class TestFileParser {

    private File tempFile;

    @AfterEach
    public void cleanup() {
        if (tempFile != null && tempFile.exists()) {
            tempFile.delete();
        }
    }

    private File createTempFile(String content) throws IOException {
        tempFile = File.createTempFile("test_story", ".mini.twee");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(content);
        }
        return tempFile;
    }

    @Test
    public void testParseValidFile() throws IOException {
        String content = """
            :: StoryTitle
            My Great Story
            
            :: StoryData
            { "start": 42 }
            
            :: 42
            You wake up in a strange room.
            [[Look around->1]]
            [[Go back to sleep->2]]
            
            :: 1
            The room is dark.
            
            :: 2
            You drift back into dreams.
            """;

        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());

        assertEquals("My Great Story", story.getTitle());
        assertEquals(42, story.getStartId());
        assertEquals(3, story.getNodes().size());

        Node start = story.getNode(42);
        assertNotNull(start);
        assertEquals("You wake up in a strange room.", start.getText());
        List<Action> actions = start.getChoices();
        assertEquals(2, actions.size());
        assertEquals("Look around", actions.get(0).getText());
        assertEquals(1, actions.get(0).getTargetId());
    }

    @Test
    public void testMissingTitle() throws IOException {
        String content = """
            :: 1
            Hello.
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        assertEquals("Untitled Story", story.getTitle());
    }

    @Test
    public void testMissingStoryData() throws IOException {
        String content = """
            :: StoryTitle
            Hello
            
            :: 1
            Intro text.
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        assertEquals(1, story.getStartId()); // par défaut
    }

    @Test
    public void testMalformedActionLine() throws IOException {
        String content = """
            :: 1
            Some text with [[bad action format]
            [[Correct action->2]]
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());

        Node node = story.getNode(1);
        assertEquals(1, node.getChoices().size());
        assertEquals("Correct action", node.getChoices().get(0).getText());
        assertEquals(2, node.getChoices().get(0).getTargetId());
    }

    @Test
    public void testInvalidNodeId() throws IOException {
        String content = """
            :: notAnId
            This line should be ignored.
            
            :: 1
            Valid node.
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        assertEquals(1, story.getNodes().size());
        assertTrue(story.getNodes().containsKey(1));
    }

    @Test
    public void testMultilineNodeText() throws IOException {
        String content = """
            :: 1
            Line one.
            Line two.
            [[Next->2]]
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());

        Node node = story.getNode(1);
        assertTrue(node.getText().contains("Line one."));
        assertTrue(node.getText().contains("Line two."));
    }

    @Test
    public void testIOException() {
        assertThrows(IOException.class, () -> {
            FileParser.parseFile("nonexistent_file.twee");
        });
    }

    @Test
    public void testInvalidStartIdInStoryData() throws IOException {
        String content = """
            :: StoryData
            { "start": "not_a_number" }
            
            :: 1
            Hello!
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        assertEquals(1, story.getStartId()); // valeur par défaut
    }
    
    @Test
    public void testEmptyNodeText() throws IOException {
        String content = """
            :: 1
            [[Go somewhere->2]]
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        Node node = story.getNode(1);
        assertEquals("", node.getText().trim());
        assertEquals(1, node.getChoices().size());
    }

    @Test
    public void testMultipleActionsSameLine() throws IOException {
        String content = """
            :: 1
            Choose wisely: [[Yes->2]] or [[No->3]]
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        Node node = story.getNode(1);
        assertEquals(2, node.getChoices().size());
    }

    @Test
    public void testActionToUndefinedNode() throws IOException {
        String content = """
            :: 1
            [[Go->99]]
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        Node node = story.getNode(1);
        assertEquals(1, node.getChoices().size());
        assertEquals(99, node.getChoices().get(0).getTargetId());
        // Pas d'erreur même si node 99 n'est pas défini
    }

    @Test
    public void testDuplicateNodeId() throws IOException {
        String content = """
            :: 1
            First version.
            
            :: 1
            Overwritten version.
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        Node node = story.getNode(1);
        assertEquals("Overwritten version.", node.getText().trim());
    }

    @Test
    public void testEmptyFile() throws IOException {
        String content = "";
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        assertTrue(story.getNodes().isEmpty());
        assertEquals("Untitled Story", story.getTitle());
    }

    @Test
    public void testMultipleStoryTitleBlocks() throws IOException {
        String content = """
            :: StoryTitle
            Title One
            :: StoryTitle
            Title Two
            :: 1
            Hello
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        assertEquals("Title Two", story.getTitle()); // le dernier écrase les précédents ?
    }


    @Test
    public void testNodeWithOnlyActionsOnSeparateLines() throws IOException {
        String content = """
            :: 1
            [[Go->2]]
            [[Wait->3]]
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        Node node = story.getNode(1);
        assertEquals("", node.getText().trim());
        assertEquals(2, node.getChoices().size());
    }

    @Test
    public void testActionWithNonNumericTargetId() throws IOException {
        String content = """
            :: 1
            [[Go->abc]]
            [[Correct->2]]
            """;
        Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
        Node node = story.getNode(1);
        assertEquals(1, node.getChoices().size()); // seule la seconde est conservée
        assertEquals(2, node.getChoices().get(0).getTargetId());
    }

    // @Test
    // public void testActionWithSpacesAroundArrow() throws IOException {
    //     String content = """
    //         :: 1
    //         [[Explore -> 2]]
    //         [[Run   ->3]]
    //         """;
    //     Story story = FileParser.parseFile(createTempFile(content).getAbsolutePath());
    //     Node node = story.getNode(1);
    //     assertEquals(2, node.getChoices().size());
    //     assertEquals("Explore", node.getChoices().get(0).getText());
    // }

}
