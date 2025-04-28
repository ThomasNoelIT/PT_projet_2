package gamebook.util;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

import gamebook.error.*;

public class FileWriter {

    public static void saveStoryToFile(Story story) throws IOException, FileFormatException {
        // Appel de la méthode avec filePath généré (temporaire)
        saveStoryToFile(story, "");
    }
    

    // Sauvegarde d'une histoire entière dans le format Twee
    public static void saveStoryToFile(Story story, String filePath) throws IOException, FileFormatException {

        if (filePath == null || filePath.isEmpty()) {
            File tempFile = File.createTempFile("story_", ".txt");
            tempFile.deleteOnExit(); // Assure que le fichier sera supprimé à la fin de l'exécution
            filePath = tempFile.getAbsolutePath();
        }

        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath))) {

            // Vérifier que le titre de l'histoire est valide
            if (story.getTitle() == null || story.getTitle().isEmpty()) {
                throw FileFormatException.missingTitle();
            }

            // Écriture du titre
            writer.write(":: StoryTitle\n");
            writer.write(story.getTitle() + "\n");

            // Écriture des métadonnées
            writer.write("\n:: StoryData\n");
            if (story.getStartId() <= 0) {
                throw FileFormatException.invalidStartId(story.getStartId() + "");
            }
            writer.write("{ \"start\": " + story.getStartId() + " }\n");

            // Écriture des noeuds
            for (Map.Entry<Integer, Node> entry : story.getNodes().entrySet()) {
                Node node = entry.getValue();

                // Vérifier que l'ID du noeud est valide
                if (node.getId() <= 0) {
                    throw FileFormatException.invalidNodeId(node.getId());
                }

                writer.write("\n:: " + node.getId() + "\n");

                // Texte du noeud
                String nodeText = node.getText().trim();
                if (nodeText.isEmpty()) {
                    throw FileFormatException.missingNodeText(node.getId());
                }
                for (String line : nodeText.split("\n")) {
                    writer.write(line.trim() + "\n");
                }

                // Actions du noeud
                List<Action> actions = node.getChoices();
                if (actions != null) {
                    for (Action action : actions) {
                        if (action.getTargetId() <= 0) {
                            throw FileFormatException.targetIdInvalid(action.getTargetId());
                        }
                        writer.write("[[" + action.getText() + "->" + action.getTargetId() + "]]\n");
                    }
                }
            }

        } catch (IOException e) {
            throw FileFormatException.filePathError(filePath, e);
        }
    }

    public static void saveHistoryToFile(History history, String filePath) throws InvalidHistoryException, FileFormatException, IOException {
        if (history == null) {
            throw InvalidHistoryException.emptyHistory();
        }
        if (filePath == null || filePath.isEmpty()) {
            throw FileFormatException.filePathError(filePath, new IOException("File path is null or empty."));
        }


        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(filePath, true))) {
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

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
            throw CommandExecutionException.historyOperationFailed("saveHistoryToFile");
        }
    }
}
