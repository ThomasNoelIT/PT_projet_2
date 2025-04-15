package gamebook.controller;

import gamebook.model.Story;
import gamebook.model.StoryNode;
import gamebook.model.Action;
import gamebook.util.History;
import gamebook.util.FileParser;
import gamebook.util.FileWriter;
import gamebook.view.ConsoleView;

import java.io.IOException;
import java.util.Scanner;

public class GameController {
    private Story story;
    private ConsoleView view;
    private History history;

    public GameController(String storyFilePath) {
        try {
            this.story = FileParser.parseFile(storyFilePath);
        } catch (IOException e) {
            System.out.println("Erreur de lecture du fichier : " + e.getMessage());
            System.exit(1);
        }
        this.view = new ConsoleView();
        this.history = new History();
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);
        StoryNode currentNode = story.getStartNode();

        while (true) {
            view.displayText(currentNode.getText());
            view.displayChoices(currentNode.getActions());

            if (currentNode.getActions().isEmpty()) {
                view.displayText("Fin de l'aventure !");
                break;
            }

            int choice = view.getUserChoice(currentNode.getActions().size());
            Action selectedAction = currentNode.getActions().get(choice);
            StoryNode nextNode = story.getNodeById(selectedAction.getTargetId());

            history.recordStep(currentNode, selectedAction);
            currentNode = nextNode;
        }

        askToSaveHistory();
    }

    private void askToSaveHistory() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Souhaitez-vous sauvegarder votre parcours ? (y/n) : ");
        String answer = scanner.nextLine().trim().toLowerCase();
        if (answer.equals("y")) {
            System.out.print("Nom du fichier de sauvegarde : ");
            String filePath = scanner.nextLine().trim();
            try {
                FileWriter.saveHistory(history, filePath);
                System.out.println("Historique sauvegardé avec succès.");
            } catch (IOException e) {
                System.out.println("Erreur lors de la sauvegarde : " + e.getMessage());
            }
        }
    }
}

