package gamebook.util;

import gamebook.model.Action;
import gamebook.model.Node;
import java.io.BufferedWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class FileWriter {

    public static void saveHistoryToFile(History history, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath, true))) { // `true` pour append
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

            writer.write("=== Partie du " + now.format(formatter) + " ===\n\n");

            List<Node> visited = history.getVisitedNodes();
            List<Action> choices = history.getChoices();

            for (int i = 0; i < visited.size(); i++) {
                Node node = visited.get(i);
                writer.write("[" + node.getId() + "] " + node.getTitle() + "\n");
                writer.write(node.getText().trim() + "\n");

                if (i < choices.size()) {
                    writer.write(">> Choix : " + choices.get(i).getDescription() + "\n\n");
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

