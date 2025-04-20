package gamebook.util;

import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class FileWriter {

    // Sauvegarde d'une histoire entière dans le format Twee
    public static void saveStoryToFile(Story story, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath))) {

            // Écriture du titre
            writer.write(":: StoryTitle\n");
            writer.write(story.getTitle() + "\n");

            // Écriture des métadonnées
            writer.write("\n:: StoryData\n");
            writer.write("{ \"start\": " + story.getStartId() + " }\n");

            // Écriture des noeuds
            for (Map.Entry<Integer, Node> entry : story.getNodes().entrySet()) {
                Node node = entry.getValue();

                writer.write("\n:: " + node.getId() + "\n");

                // Texte du noeud
                for (String line : node.getText().split("\n")) {
                    writer.write(line.trim() + "\n");
                }

                // Actions du noeud
                List<Action> actions = node.getChoices();
                if (actions != null) {
                    for (Action action : actions) {
                        writer.write("[[" + action.getText() + "->" + action.getTargetId() + "]]\n");
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture de l'histoire : " + e.getMessage());
        }
    }

    // Ton ancienne méthode : Sauvegarde d’un historique de partie
    public static void saveHistoryToFile(History history, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath, true))) {
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            writer.write("=== Partie du " + now.format(formatter) + " ===\n\n");

            List<Node> visited = history.getVisitedNodes();
            List<Action> choices = history.getChoices();

            for (int i = 0; i < visited.size(); i++) {
                Node node = visited.get(i);
                writer.write("[" + node.getId() + "]\n");
                writer.write(node.getText().trim() + "\n");

                if (i < choices.size()) {
                    writer.write(">> Choix : " + choices.get(i).getText() + "\n\n");
                } else {
                    writer.write(">> Fin de la partie\n\n");
                }
            }

            writer.write("\n\n");
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier : " + e.getMessage());
        }
    }
}
