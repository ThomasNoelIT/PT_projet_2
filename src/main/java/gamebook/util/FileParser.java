package gamebook.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

public class FileParser {

    public static Story parseFile(String filePath) throws IOException {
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
                        String titleLine = reader.readLine();
                        if (titleLine != null) {
                            title = titleLine.trim();
                        } else {
                            System.err.println("Warning: missing title after :: StoryTitle");
                        }
                    } else if (header.equalsIgnoreCase("StoryData")) {
                        String jsonLine = reader.readLine();
                        if (jsonLine != null && jsonLine.contains("\"start\"")) {
                            try {
                                startId = Integer.parseInt(jsonLine.replaceAll("[^0-9]", ""));
                            } catch (NumberFormatException e) {
                                System.err.println("Warning: could not parse startId from StoryData");
                            }
                        } else {
                            System.err.println("Warning: missing or malformed line after :: StoryData");
                        }
                    } else {
                        try {
                            currentNodeId = Integer.parseInt(header);
                        } catch (NumberFormatException e) {
                            currentNodeId = -1; // ligne malformée
                        }
                    }
                    
                } else {
                    // Texte ou action
                    Matcher matcher = actionPattern.matcher(line);
                    if (matcher.find()) {
                        // Il peut y avoir plusieurs actions sur une ligne
                        matcher.reset();
                        while (matcher.find()) {
                            String actionText = matcher.group(1).trim();
                            int targetId = Integer.parseInt(matcher.group(2).trim());
                            currentActions.add(new Action(actionText, targetId));
                        }
                    } else {
                        currentText.append(line).append("\n");
                    }
                }
            }

            // Dernier bloc
            if (currentNodeId != -1) {
                Node node = new Node(currentNodeId, currentText.toString().trim());
                node.setChoices(currentActions);
                nodes.put(currentNodeId, node);
            }

            // Création de l'histoire
            Story story = new Story(title, startId);
            story.setNodes(nodes);
            story.setFilePath(filePath);
            return story;
        }
    }
}
