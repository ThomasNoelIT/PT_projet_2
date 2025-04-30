
package gamebook.view;

import java.io.IOException;
import java.util.Scanner;

import gamebook.controller.GameBookController;
import gamebook.dto.NodeDTO;

public class GameBookCLI {
    private final Scanner scanner = new Scanner(System.in);
    private final GameBookController controller;
    private boolean inHistoryView = false;

    public GameBookCLI(GameBookController controller) {
        this.controller = controller;
    }

    public void start() {
        System.out.println("=== Gamebook Editor ===");
        while (true) {
            String prompt = inHistoryView ? "[HISTORY MODE] >>" : "[MAIN MODE] >>";
            String input = ask(prompt);
            if (input.isBlank()) continue;
    
            String[] parts = input.trim().split("\\s+", 2);
            String command = parts[0];
            String args = parts.length > 1 ? parts[1] : "";
    
            try {
                if (inHistoryView) {
                    processHistoryView(command, args);
                } else {
                    processCommand(command, args);
                }
                // System.out.println("[OK] Command executed : " + command + (args.isEmpty() ? "" : " " + args));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }    

    private void printHelp() {
        System.out.println("\n=== Available Commands ===");
        System.out.println("open <filename>             - Open a gamebook file");
        System.out.println("save [<filename>]           - Save the gamebook to a file");
        System.out.println("node [<id>]                 - Go to a node (default = 1)");
        System.out.println("set text <text>             - Set text for current node (use '\\' for line breaks)");
        System.out.println("set action <i> <t> <l>      - Set action i to target t with label l");
        System.out.println("set ids <from> <to> <diff>  - Change node IDs");
        System.out.println("history                     - View command history");
        System.out.println("undo                        - Undo last change");
        System.out.println("redo                        - Redo last undone change");
        System.out.println("help                        - Show this help");
        System.out.println("exit                        - Quit the program");
        System.out.println();
    }    

    private void processHistoryView(String command, String args) {
        switch (command) {
            case "revert" -> {
                int index = Integer.parseInt(args);
                controller.revert(index);
                inHistoryView = false;
                System.out.println("Reverted to state " + index);
                System.out.println("Returning to main CLI.");
            }
            case "back" -> {
                inHistoryView = false;
                System.out.println("Returning to main CLI.");
            }
            case "help" -> printHistoryHelp();
            case "exit" -> exitProgram();
            default -> System.out.println("Only 'revert <index>', 'back', 'help' or 'exit' allowed in history view. Type 'help' for more information.");
        }
    }

    private void printHistoryHelp() {
        System.out.println("\n=== History Mode Commands ===");
        System.out.println("revert <index> - Revert to the state at the given index");
        System.out.println("back           - Return to main command interface");
        System.out.println("help           - Show this help message");
        System.out.println("exit           - Quit the program");
        System.out.println();
    }
    
    private void processCommand(String command, String args) {
        command = mapShortCommand(command);
        
        switch (command) {
            case "open" -> handleOpen(args);
            case "save" -> handleSave(args);
            case "node" -> handleNode(args);
            case "set" -> handleSet(args);
            case "history" -> handleHistory();
            case "undo" -> handleUndo();
            case "redo" -> handleRedo();
            case "exit" -> exitProgram();
            case "help" -> printHelp();
            default -> System.out.println("Unknown command. Type 'help' for more information.");
        }
    }
    
    private String mapShortCommand(String command) {
        return switch (command) {
            case "o" -> "open";
            case "s" -> "save";
            case "n" -> "node";
            case "u" -> "undo";
            case "r" -> "redo";
            case "h" -> "help";
            case "x" -> "exit";
            case "his" -> "history";
            default -> command;
        };
    }
    

    // private void handleOpen(String args) {
    //     controller.loadFile(args);
    //     System.out.println("File loaded.");
    //     showCurrentNode();
    // }

    private void handleOpen(String args) {
        String filePath = args;
    
        // Keep asking for a path until the file exists
        while (!new java.io.File(filePath).exists()) {
            System.out.println("The file '" + filePath + "' does not exist. Please try again.");
            filePath = ask("Enter the name of the file to open:");
            if (filePath.isBlank()) {
                System.out.println("Command cancelled.");
                return;
            }
        }
    
        // If we reach here, the file exists
        controller.loadFile(filePath);
        System.out.println("File loaded.");
        showCurrentNode();
    }
    
    

    private void handleSave(String args) {
        String filePath = args.isBlank() ? "defaultFile.txt" : args;
        
        try {
            // Si le fichier n'existe pas, crée-le
            java.io.File file = new java.io.File(filePath);
            if (!file.exists()) {
                file.createNewFile();
                System.out.println("File '" + filePath + "' did not exist, so it has been created.");
            }

            controller.save(filePath);
            System.out.println("File saved.");
        } catch (IOException e) {
            System.out.println("Error while saving the file: " + e.getMessage());
        }
    }


    private void handleNode(String args) {
        if (args.isBlank()) {
            controller.getStartNodeId();
        } else {
            int id = Integer.parseInt(args);
            controller.goToNode(id);
        }
        showCurrentNode();
    }

    private void handleSet(String args) {
        if (args.startsWith("text ")) {
            String newText = args.substring(5).replace("\\", "\n");
            controller.setCurrentNodeText(newText);
            System.out.println("Text updated.");
        } else if (args.startsWith("action ")) {
            String[] tokens = args.substring(7).split("\\s+", 3);
            if (tokens.length < 3) {
                System.out.println("Invalid format. Usage: set action <index> <target> <label>");
                return;
            }
            try {
                int index = Integer.parseInt(tokens[0]);
                int target = Integer.parseInt(tokens[1]);
                String label = tokens[2];
                controller.setAction(index, target, label);
                System.out.println("Action updated.");
            } catch (NumberFormatException e) {
                System.out.println("Error: index and target must be valid integers.");
            }
        } else if (args.startsWith("ids ")) {
            String[] tokens = args.substring(4).split("\\s+");
            if (tokens.length != 3) {
                System.out.println("Usage: set ids <from> <to> <+/-diff>");
                return;
            }
            try {
                int from = Integer.parseInt(tokens[0]);
                int to = Integer.parseInt(tokens[1]);
                int diff = Integer.parseInt(tokens[2]);
                controller.changeNodeIds(from, to, diff);
                System.out.println("Node IDs updated.");
            } catch (NumberFormatException e) {
                System.out.println("Error: from, to, and diff must be valid integers.");
            }
        } else {
            System.out.println("Unknown set command.");
        }
        showCurrentNode();
    }

    private void handleUndo() {
        controller.undo();
        System.out.println("Undo executed.");
        showCurrentNode();
    }
    
    private void handleRedo() {
        controller.redo();
        System.out.println("Redo executed.");
        showCurrentNode();
    }

    private void handleHistory() {
        System.out.println("History view enabled.");
        controller.showHistory();
        inHistoryView = true;
    }

    private void showCurrentNode() {
        NodeDTO node = controller.getCurrentNode();
        if (node == null) {
            System.out.println("No node selected.");
            return;
        }
        System.out.println("\n--- Node " + node.getId() + " ---");
        System.out.println("Story Title: " + controller.getStoryTitle());
        System.out.println("Start Node: " + controller.getStartNodeId());
        System.out.println("Current Node ID: " + node.getId());
        System.out.println("Node Text:\n" + node.getText());
        int i = 1;
        for (String action : node.getChoices()) {
            System.out.println(i++ + ") " + action);
        }
    }

    private String ask(String prompt) {
        System.out.print(prompt + " ");
        try {
            String input = scanner.nextLine();
            return input != null ? input.trim() : "";
        } catch (Exception e) {
            System.out.println("Input error: " + e.getMessage());
            return "";
        }
    }

    private void exitProgram() {
        scanner.close();
        System.out.println("Goodbye!");
        System.exit(0);
    }
}
