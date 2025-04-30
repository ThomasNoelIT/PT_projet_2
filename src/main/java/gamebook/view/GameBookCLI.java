package gamebook.view;
import java.util.Scanner;

import gamebook.controller.GameBookController;
import gamebook.dto.NodeDTO;
import gamebook.error.ControlleurError;


public class GameBookCLI {
    private final Scanner scanner = new Scanner(System.in);
    private final GameBookController controller;

    public GameBookCLI(GameBookController controller) {
        this.controller = controller;
    }

    public void start() {
        System.out.println("=== Gamebook Editor ===");
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            // System.out.println("\n");
            //try {
                switch (choice) {
                    case "1" -> loadFile();
                    case "2" -> viewCurrentNode();
                    case "3" -> editCurrentNodeText();
                    case "4" -> setAction();
                    case "5" -> goToNode();
                    case "6" -> saveStory();
                    case "7" -> controller.undo();
                    case "8" -> controller.redo();
                    case "9" -> controller.showHistory();
                    case "10" -> revertHistory();
                    case "11" -> changeNodeIds();
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            // } catch (Exception e) {
            //     throw ControlleurError.invalidMenuOption(choice);
            // }
        }
    }

    private void showMenu() {

        System.out.println("\n--- Menu ---");
        System.out.println("1. Load story file");
        System.out.println("2. View current node");
        System.out.println("3. Edit current node text");
        System.out.println("4. Add or update action");
        System.out.println("5. Go to another node");
        System.out.println("6. Save story");
        System.out.println("7. Undo");
        System.out.println("8. Redo");
        System.out.println("9. Show history");
        System.out.println("10. Revert to previous version");
        System.out.println("11. Change node IDs");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void loadFile() {
        try {
            System.out.print("Enter file path: ");
            String path = scanner.nextLine().trim();
            if (path.isEmpty()) {
                System.out.println("File path cannot be empty.");
                System.out.println("Defaulting to example.mini.twee");
                path = "example.mini.twee";
            }
            controller.loadFile(path);
        } catch (Exception e) {
            throw ControlleurError.errorLoadingFile(e);
        }
    }

    private void viewCurrentNode() {
        try {
            NodeDTO node = controller.getCurrentNode();
            if (node != null) {
                System.out.println("\n--- Node " + node.getId() + " ---");
                System.out.println(node.getText());
                int i = 1;
                for (String action : node.getChoices()) {
                    System.out.println(i++ + ". " + action);
                }
            } else {
                System.out.println("No node loaded.");
            }
        } catch (Exception e) {
            throw ControlleurError.errorGettingCurrentNode(e);
        }
    }

    private void editCurrentNodeText() {
        try {
            NodeDTO node = controller.getCurrentNode();
            if (node == null) {
                System.out.println("No node loaded.");
                return;
            }

            System.out.println("Current text:\n" + node.getText());
            System.out.println("Enter new text:");
            String newText = scanner.nextLine();
            controller.setCurrentNodeText(newText);
            System.out.println("Text updated.");
        } catch (Exception e) {
            throw ControlleurError.errorSettingNodeText(e);
        }
    }

    private void setAction() {
        try {
            System.out.print("Action index: ");
            int index = Integer.parseInt(scanner.nextLine());

            System.out.print("Target node ID: ");
            int targetId = Integer.parseInt(scanner.nextLine());

            System.out.print("Label: ");
            String label = scanner.nextLine();

            controller.setAction(index, targetId, label);
            System.out.println("Action updated.");
        } catch (NumberFormatException e) {
            System.err.println("Invalid number format: " + e.getMessage());
            System.out.println("Please enter a valid integer.");
        } catch (Exception e) {
            throw ControlleurError.errorSettingAction(e);
        }
    }

    private void goToNode() {
        try {
            System.out.print("Enter node ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            controller.goToNode(id);
            System.out.println("Moved to node " + id);
        } catch (NumberFormatException e) {
            System.err.println("Invalid node ID format: " + e.getMessage());
            System.out.println("Please enter a valid integer.");
        } catch (Exception e) {
            throw ControlleurError.errorNavigatingToNode(e);
        }
    }

    private void saveStory() {
        try {
            System.out.print("File name to save to: ");
            String path = scanner.nextLine().trim();
            if (path.isEmpty()) {
                System.out.println("File path cannot be empty.");
                System.out.println("Defaulting to example.mini.twee");
                path = "example.mini.twee";
            }
            controller.save(path);
            System.out.println("Story saved.");
        } catch (Exception e) {
            throw ControlleurError.errorSavingFile(e);
        }
    }
    private void revertHistory() {
        try {
            System.out.print("Enter how many steps to revert: ");
            int steps = Integer.parseInt(scanner.nextLine());
            controller.revert(steps);
            System.out.println("Reverted " + steps + " step(s).");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        }
        //gérer erreur
    }
    
    private void changeNodeIds() {
        try {
            System.out.print("Enter starting ID: ");
            int from = Integer.parseInt(scanner.nextLine());
    
            System.out.print("Enter ending ID: ");
            int to = Integer.parseInt(scanner.nextLine());
    
            System.out.print("Enter offset (positive or negative): ");
            int diff = Integer.parseInt(scanner.nextLine());
    
            controller.changeNodeIds(from, to, diff);
            System.out.println("Node IDs changed.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        }
        //gérer erreur
    }
    
}
