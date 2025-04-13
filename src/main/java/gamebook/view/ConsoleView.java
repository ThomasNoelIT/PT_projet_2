package gamebook.view;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    public void displayText(String text) {
        System.out.println(text);
    }

    public void displayChoices(List<?> choices) {
        for (int i = 0; i < choices.size(); i++) {
            System.out.println((i + 1) + ". " + choices.get(i).toString());
        }
    }

    public int getUserChoice(Scanner scanner, int max) {
        int choice = -1;
        while (choice < 1 || choice > max) {
            System.out.print("Votre choix : ");
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                scanner.next(); // ignore invalid input
            }
        }
        return choice;
    }
}
