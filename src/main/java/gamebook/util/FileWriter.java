package gamebook.util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import gamebook.exception.ExceptionHandler;
import gamebook.exception.InvalidDataFormatException;
import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

/**
 * A utility class responsible for handling file operations related to saving game stories and session histories.
 */
public class FileWriter {

    // Save the entire story in Twee format
    public static void saveStoryToFile(Story story, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath))) {
            
            // Handle exceptions if writer is null or filePath is invalid
            if (filePath == null || filePath.isEmpty()) {
                throw new InvalidDataFormatException("The file path is invalid.");
            }

            // Write the title
            writer.write(":: StoryTitle\n");
            if (story.getTitle() == null || story.getTitle().isEmpty()) {
                throw new InvalidDataFormatException("The story title is invalid.");
            }
            writer.write(story.getTitle() + "\n");

            // Write the metadata
            writer.write("\n:: StoryData\n");
            writer.write("{ \"start\": " + story.getStartId() + " }\n");

            // Write the nodes
            for (Map.Entry<Integer, Node> entry : story.getNodes().entrySet()) {
                Node node = entry.getValue();

                writer.write("\n:: " + node.getId() + "\n");

                // Node text
                if (node.getText() == null) {
                    throw new InvalidDataFormatException("The text of node with ID " + node.getId() + " is null.");
                }
                for (String line : node.getText().split("\n")) {
                    writer.write(line.trim() + "\n");
                }

                // Node actions
                List<Action> actions = node.getChoices();
                if (actions != null) {
                    for (Action action : actions) {
                        // Check if the action is valid
                        if (action.getText() == null || action.getText().isEmpty()) {
                            throw new InvalidDataFormatException("Action in node " + node.getId() + " is invalid.");
                        }
                        if (action.getTargetId() <= 0) {
                            throw new InvalidDataFormatException("The target ID for the action is invalid for node " + node.getId());
                        }
                        writer.write("[[" + action.getText() + "->" + action.getTargetId() + "]]\n");
                    }
                }
            }

        } catch (IOException | InvalidDataFormatException e) {
            ExceptionHandler.handleException(e);
        }
    }
}
