package gamebook.controller;

import gamebook.model.StoryNode;
import gamebook.view.ConsoleView;

import java.util.Scanner;

public class GameController {
    private StoryNode currentNode;
    private final ConsoleView view;

    public GameController(StoryNode startNode) {
        this.currentNode = startNode;
        this.view = new ConsoleView();
    }

    public void startGame() {
        Scanner scanner = new Scanner(System.in);

        while (currentNode != null) {
            view.displayText(currentNode.getText());

            if (currentNode.getChoices() == null || currentNode.getChoices().isEmpty()) {
                view.displayText("Fin de l'aventure !");
                break;
            }

            view.displayChoices(currentNode.getChoices());

            int choice = view.getUserChoice(scanner, currentNode.getChoices().size());
            currentNode = currentNode.getChoices().get(choice - 1);
        }

        scanner.close();
    }
}
