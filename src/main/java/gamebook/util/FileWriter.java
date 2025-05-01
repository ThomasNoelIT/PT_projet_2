package gamebook.util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import gamebook.exception.InvalidDataFormatException;
import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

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

        } catch (IOException e) {
            // Handle IOException during file writing
            System.err.println("Error writing the story: " + e.getMessage());
            // Optionally, rethrow the exception for more detailed tracking
        } catch (InvalidDataFormatException e) {
            // Handle data format exceptions
            System.err.println("Data format error: " + e.getMessage());
        }
    }

    // Save a game session history
    public static void saveHistoryToFile(History history, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath, true))) {
            if (filePath == null || filePath.isEmpty()) {
                throw new InvalidDataFormatException("The file path is invalid.");
            }

            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            writer.write("=== Game session on " + now.format(formatter) + " ===\n\n");

            // Check history data
            if (history == null) {
                throw new InvalidDataFormatException("History is null.");
            }

            List<Node> visited = history.getVisitedNodes();
            List<Action> choices = history.getChoices();

            if (visited == null || choices == null) {
                throw new InvalidDataFormatException("History data is malformed.");
            }

            for (int i = 0; i < visited.size(); i++) {
                Node node = visited.get(i);
                writer.write("[" + node.getId() + "]\n");
                writer.write(node.getText().trim() + "\n");

                if (i < choices.size()) {
                    // Check if the action is valid
                    if (choices.get(i).getText() == null || choices.get(i).getText().isEmpty()) {
                        throw new InvalidDataFormatException("Action at node " + node.getId() + " is invalid.");
                    }
                    writer.write(">> Choice: " + choices.get(i).getText() + "\n\n");
                } else {
                    writer.write(">> End of the game session\n\n");
                }
            }

            writer.write("\n\n");
        } catch (IOException e) {
            // Handle IOException during file writing
            System.err.println("Error writing the file: " + e.getMessage());
            // Optionally, rethrow the exception for more detailed tracking
        } catch (InvalidDataFormatException e) {
            // Handle data format exceptions
            System.err.println("Data format error: " + e.getMessage());
        }
    }
}
