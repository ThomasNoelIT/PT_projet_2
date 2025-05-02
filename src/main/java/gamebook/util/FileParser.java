package gamebook.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import gamebook.exception.ExceptionHandler;
import gamebook.exception.InvalidDataFormatException;
import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

/**
 * The FileParser class provides functionality to parse a structured text file
 * and convert it into a {@link Story} object that represents a story with nodes
 * and actions.
 *
 * This parser is designed to interpret custom text files with predefined sections
 * and formatting rules that include story metadata, nodes, and actions.
 */
public class FileParser {

    public static Story parseFile(String filePath) throws IOException, InvalidDataFormatException {
        File file = new File(filePath);
        if (!file.exists() || !file.isFile()) {
            throw new InvalidDataFormatException("File does not exist or is not a valid file: " + filePath);
        }        
        Map<Integer, Node> nodes = new HashMap<>();
        String title = "Untitled Story";
        int startId = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int currentNodeId = -1;
            StringBuilder currentText = new StringBuilder();
            List<Action> currentActions = new ArrayList<>();

            Pattern actionPattern = Pattern.compile("\\[\\[(.*?)\\-\\>(\\d+)\\]\\]");

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                // Nouveau bloc
                if (line.startsWith("::")) {
                    // Sauvegarde du bloc précédent
                    if (currentNodeId != -1) {
                        Node node = new Node(currentNodeId, currentText.toString().trim());
                        node.setChoices(currentActions);
                        nodes.put(currentNodeId, node);
                        currentText = new StringBuilder();
                        currentActions = new ArrayList<>();
                        currentNodeId = -1;
                    }

                    String header = line.substring(2).trim();

                    if (header.equalsIgnoreCase("StoryTitle")) {
                        String rawTitle = reader.readLine();
                        if (rawTitle == null) {
                            throw new InvalidDataFormatException("StoryTitle section is empty or malformed.");
                        }
                        title = rawTitle.trim();
                    } else if (header.equalsIgnoreCase("StoryData")) {
                        String rawJson = reader.readLine();
                        if (rawJson == null) {
                            throw new InvalidDataFormatException("StoryData section is empty or malformed.");
                        }
                        String json = rawJson.trim();
                        if (json.contains("\"start\"")) {
                            try {
                                startId = Integer.parseInt(json.replaceAll("[^0-9]", ""));
                            } catch (NumberFormatException e) {
                                throw new InvalidDataFormatException("Invalid startId format in StoryData section.");
                            }
                        }
                        
                    }
                     else {
                        try {
                            currentNodeId = Integer.parseInt(header);
                        } catch (NumberFormatException e) {
                            ExceptionHandler.handleException(e);
                            currentNodeId = -1;
                        }
                    }
                } else {
                    Matcher matcher = actionPattern.matcher(line);
                    if (matcher.find()) {
                        matcher.reset();
                        while (matcher.find()) {
                            String actionText = matcher.group(1).trim();
                            try {
                                int targetId = Integer.parseInt(matcher.group(2).trim());
                                currentActions.add(new Action(actionText, targetId));
                            } catch (NumberFormatException e) {
                                ExceptionHandler.handleException(e);
                            }
                        }
                    } else {
                        currentText.append(line).append("\n");
                    }
                }
            }

            // Dernier bloc
            if (currentNodeId != -1) {
                Node node = new Node(currentNodeId, currentText.toString().trim());
                if (nodes.containsKey(currentNodeId)) {
                    throw new InvalidDataFormatException("Duplicate node ID found: " + currentNodeId);
                }                
                node.setChoices(currentActions);
                nodes.put(currentNodeId, node);
            }

            // Création de l'histoire
            Story story = new Story(title, startId);
            story.setNodes(nodes);
            story.setFilePath(filePath);
            return story;
        } catch (IOException e) {
            throw new IOException("Error reading the file: " + filePath, e);
        }
    }
}
