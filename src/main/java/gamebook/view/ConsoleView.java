package gamebook.view;

import gamebook.model.StoryNode;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    public void displayText(String text) {
        System.out.println("\n" + text + "\n");
    }

    public void displayChoices(List<StoryNode> choices) {
        for (int i = 0; i < choices.size(); i++) {
            System.out.println((i + 1) + ". " + choices.get(i).getText());
        }
        System.out.print("Votre choix : ");
    }

    public int getUserChoice(Scanner scanner, int maxChoice) {
        int choice = -1;
        while (choice < 1 || choice > maxChoice) {
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                scanner.next(); // on ignore les entrées non numériques
            }
            if (choice < 1 || choice > maxChoice) {
                System.out.print("Choix invalide, réessayez : ");
            }
        }
        return choice;
    }
}
