package gamebook.view;

import gamebook.model.StoryNode;
import gamebook.model.Action;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {
    private final Scanner scanner;
    private boolean debugMode = false;

    public ConsoleView() {
        scanner = new Scanner(System.in);
    }

    public void enableDebugMode() {
        debugMode = true;
    }

    public void displayNode(StoryNode node) {
        System.out.println("\n=== " + node.getTitle() + " ===");
        System.out.println(node.getText());

        if (debugMode) {
            System.out.println("[Debug] Node ID : " + node.getId());
        }

        System.out.println();
        List<Action> actions = node.getActions();
        for (int i = 0; i < actions.size(); i++) {
            Action a = actions.get(i);
            System.out.print((i + 1) + ". " + a.getText());
            if (debugMode) {
                System.out.print(" [→ " + a.getTargetId() + "]");
            }
            System.out.println();
        }

        System.out.println("\n(h) Historique   (d) Toggle Debug   (q) Quitter");
    }

    public String getRawInput() {
        System.out.print("Votre choix : ");
        return scanner.nextLine().trim().toLowerCase();
    }

    public int getUserChoice(int maxChoice) {
        while (true) {
            String input = getRawInput();

            switch (input) {
                case "h":
                    return -2; // code spécial pour "historique"
                case "d":
                    debugMode = !debugMode;
                    System.out.println("Mode debug " + (debugMode ? "activé." : "désactivé."));
                    continue;
                case "q":
                    return -3; // code spécial pour "quitter"
            }

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= maxChoice) {
                    return choice - 1;
                }
            } catch (NumberFormatException ignored) {
            }

            System.out.println("Entrée invalide. Veuillez entrer un numéro ou une commande (h/d/q).");
        }
    }

    public void showHistory(List<String> history) {
        System.out.println("\n=== Historique ===");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
        System.out.println("==================\n");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showError(String errorMessage) {
        System.err.println("Erreur : " + errorMessage);
    }

    public void close() {
        scanner.close();
    }
}

