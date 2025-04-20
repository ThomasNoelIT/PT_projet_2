package gamebook.util;

import gamebook.model.Action;
import gamebook.model.Story;
import gamebook.model.Node;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class FileParser {

    public static Story parseFile(String filePath) throws IOException {
        Map<Integer, Node> nodes = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;
            int id = -1;
            String title = null;
            StringBuilder textBuilder = new StringBuilder();
            List<String> rawActions = new ArrayList<>();

            while ((line = reader.readLine()) != null) {
            line = line.trim();

            if (line.startsWith("#") || line.isEmpty()) {
                continue;
            }

            if (line.startsWith("id:")) {
                if (id != -1) {
                    // enregistrer le noeud précédent
                    Node node = new Node(id, title, textBuilder.toString());
                    nodes.put(id, node);
                    node.setRawActions(rawActions);
                    textBuilder = new StringBuilder();
                    rawActions = new ArrayList<>();
                }
                id = Integer.parseInt(line.substring(3).trim());
            } else if (line.startsWith("title:")) {
                title = line.substring(6).trim();
            } else if (line.startsWith("text:")) {
                textBuilder.append(line.substring(5).trim()).append("\n");
            } else if (line.startsWith("actions:")) {
                // ignore cette ligne, les vraies actions arrivent après avec "-"
            } else if (line.startsWith("-")) {
                rawActions.add(line.substring(1).trim());
            } else {
                textBuilder.append(line).append("\n");
            }
        }

        // Ajouter le dernier noeud
        if (id != -1) {
            Node node = new Node(id, title, textBuilder.toString());
            node.setRawActions(rawActions);
            nodes.put(id, node);
        }

        // Deuxième passe : construire les actions
        for (Node node : nodes.values()) {
            List<Action> actions = new ArrayList<>();
            for (Action rawAction : node.getRawActions()) {
                String raw = rawAction.getDescription();
                if (raw.toLowerCase().startsWith("fin")) {
                    actions.add(new Action("Fin du jeu",0, true)); // -1 = fin
                    continue;
                }
                String[] parts = raw.split("->");
                if (parts.length == 2) {
                    String actionText = parts[0].trim();
                    int targetId = Integer.parseInt(parts[1].trim());
                    actions.add(new Action(actionText, targetId,false));
                }
            }
            node.setActions(actions);
        }

                return new Story(nodes.toString(), 1); // 1 est l'id de départ
            }
        }
    }


