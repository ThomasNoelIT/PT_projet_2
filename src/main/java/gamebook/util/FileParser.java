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

import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

public class FileParser {

    public static Story parseFile(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists() || !file.isFile()) {
            throw new IOException("Le fichier spécifié est introuvable ou invalide : " + filePath);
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
                        title = reader.readLine().trim();
                    } else if (header.equalsIgnoreCase("StoryData")) {
                        String json = reader.readLine().trim();
                        if (json.contains("\"start\"")) {
                            startId = Integer.parseInt(json.replaceAll("[^0-9]", ""));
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
