
package gamebook.view;

import java.io.IOException;
import java.util.Scanner;

import gamebook.controller.GameBookController;
import gamebook.dto.NodeDTO;
import gamebook.exception.ExceptionHandler;
import gamebook.exception.InvalidDataFormatException;

/**
 * A Command Line Interface (CLI) for managing and editing a gamebook using commands.
 * This class acts as the user interface for interacting with a gamebook controller, allowing users to
 * load files, navigate nodes, edit text or actions, view history, and manage the state of the gamebook.
 */
public class GameBookCLI {
    private final Scanner scanner = new Scanner(System.in);
    private final GameBookController controller;
    private boolean inHistoryView = false;
    private boolean isFileLoaded = false;
    private String currentFilePath = "";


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
            } catch (InvalidDataFormatException | IOException e) {
                ExceptionHandler.handleException(e);
            }
            
        }
    }    

    private void printHelp() {
        System.out.println("\n=== Available Commands ===");
    
        System.out.println(" File Operations:");
        System.out.println("  open <filename>      (o)   - Open a gamebook file");
        System.out.println("  save [<filename>]    (s)   - Save the gamebook to a file");
    
        System.out.println("\n Navigation & Edition:");
        System.out.println("  node [<id>]          (n)   - Go to a node (default = 1)");
        System.out.println("  show                       - Show current node");
        System.out.println("  set text <text>            - Set text for current node (use '\\' for line breaks)");
        System.out.println("  set action <i> <t> <l>     - Set action i to target t with label l");
        System.out.println("  set ids <from> <to> <diff> - Change node IDs");
    
        System.out.println("\n History & State:");
        System.out.println("  history              (his) - View command history");
        System.out.println("  undo                 (u)   - Undo last change");
        System.out.println("  redo                 (r)   - Redo last undone change");
    
        System.out.println("\n Miscellaneous:");
        System.out.println("  help                 (h)   - Show this help message");
        System.out.println("  exit                 (x)   - Quit the program\n");
    }
    

    private void processHistoryView(String command, String args) {
        command = mapShortCommand(command);
    
        switch (command) {
            case "revert" -> {
                try {
                    int index = Integer.parseInt(args);
                    controller.revert(index);
                    inHistoryView = false;
                    System.out.println("Reverted to state " + index);
                    System.out.println("Returning to main CLI.");
                    showCurrentNode();
                } catch (NumberFormatException e) {
                    System.out.println("Invalid index. Usage: revert <index>");
                }
            }
            case "back" -> {
                inHistoryView = false;
                System.out.println("Returning to main CLI.");
                showCurrentNode();
            }
            case "help" -> printHistoryHelp();
            case "exit" -> exitProgram();
            default -> System.out.println("Only 'revert <index>', 'back', 'help' or 'exit' allowed in history view. Type 'help' for more information.");
        }
    }
    

    private void printHistoryHelp() {
        System.out.println("\n=== History Mode Commands ===");
        System.out.println("revert <index> (rev <index>) - Revert to the state at the given index");
        System.out.println("back            (b)          - Return to main command interface");
        System.out.println("help            (h)          - Show this help message");
        System.out.println("exit            (x)          - Quit the program");
        System.out.println();
    }
    
    
    private void processCommand(String command, String args) throws InvalidDataFormatException , IOException {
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
            case "show" -> showCurrentNode();
            case "help" -> printHelp();
            default -> System.out.println("Unknown command. Type 'help' for more information.");
        }
    }
    
    private String mapShortCommand(String command) {
        return switch (command) {
            case "o"   -> "open";
            case "s"   -> "save";
            case "n"   -> "node";
            case "his" -> "history";
            case "u"   -> "undo";
            case "r"   -> "redo";
            case "x"   -> "exit";
            case "h"   -> "help";
            case "b"   -> "back";
            case "rev" -> "revert";
            default    -> command;
        };
    }
    
    
    private void handleOpen(String args) throws InvalidDataFormatException {
        String filePath = args;
        while (!new java.io.File(filePath).exists()) {
            System.out.println("The file '" + filePath + "' does not exist. Please try again.");
            filePath = ask("Enter the name of the file to open (or blank for cancel):");
            if (filePath.isBlank()) {
                System.out.println("Command cancelled.");
                return;
            }
        }
    
        controller.loadFile(filePath);
        currentFilePath = filePath;
        System.out.println("File loaded.");
        showCurrentNode();
        isFileLoaded = true;
    }
    
    
    

    private void handleSave(String args) throws IOException {
        if (!isFileLoaded) {
            if (args == null || args.isBlank() || !new java.io.File(args).exists()) {
                System.out.println("No file has been loaded yet. Please open a file before saving.");
                return;
            }
    
            try {
                controller.loadFile(args);
                currentFilePath = args;
                System.out.println("File loaded automatically before saving.");
                showCurrentNode();
                isFileLoaded = true;
            } catch (InvalidDataFormatException e) {
                System.out.println("Failed to load the file: " + e.getMessage());
                System.out.println("No file has been loaded yet. Please open a file before saving.");
                return;
            }
        }
    
        String pathToSave = args;
        if (args == null || args.isBlank()) {
            if (currentFilePath == null) {
                System.out.println("No previous file path known. Please provide a filename.");
                return;
            }
            pathToSave = currentFilePath;
        } else {
            currentFilePath = args;
        }
    
        controller.save(pathToSave);
        System.out.println("File saved to " + pathToSave + ".");
    }
    
    



    private void handleNode(String args) {
        if (!isFileLoaded) {
            System.out.println("No file loaded. Please open a file before using 'node'.");
            return;
        }        
        if (args == null || args.isBlank()) {
            int startId = controller.getStartNodeId();
            controller.goToNode(startId);
        } else {
            try {
                int id = Integer.parseInt(args);
                controller.goToNode(id);
            } catch (NumberFormatException e) {
                ExceptionHandler.handleException(e);
                return;
            }
        }
        showCurrentNode();
    }

    private void handleSet(String args) {
        if (!isFileLoaded) {
            System.out.println("No file loaded. Please open a file before using 'set'. \n");
            return;
        }        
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
                ExceptionHandler.handleException(e);
                return;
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
                // controller.goToNode(from + diff);
            } catch (NumberFormatException e) {
                ExceptionHandler.handleException(e);
                return;
            }
        } else {
            System.out.println("Unknown set command. Type 'help' for more information.\n");
        }
        showCurrentNode();
    }

    private void handleUndo() {
        if (!isFileLoaded) {
            System.out.println("No file loaded. Cannot undo.");
            return;
        }        
        controller.undo();
        System.out.println("Undo executed.");
        showCurrentNode();
    }
    
    private void handleRedo() {
        if (!isFileLoaded) {
            System.out.println("No file loaded. Cannot redo.");
            return;
        }
        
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
    
        System.out.println("\n=== Node " + node.getId() + " ===");
        System.out.println("Title       : " + controller.getStoryTitle());
        System.out.println("Start Node  : " + controller.getStartNodeId());
        System.out.println("Current ID  : " + node.getId());
        System.out.println("------------ Text ------------");
        System.out.println(node.getText());
        System.out.println("---------- Actions -----------");
    
        int i = 1;
        for (String action : node.getChoices()) {
            System.out.println(i++ + ") " + action);
        }
        System.out.println("==============================\n");
    }
    

    private String ask(String prompt) {
        System.out.print(prompt + " ");
        try {
            String input = scanner.nextLine();
            return input != null ? input.trim() : "";
        } catch (Exception e) {
            ExceptionHandler.handleException(e);
            return "";
        }
    }

    private void exitProgram() {
        scanner.close();
        System.out.println("Goodbye!");
        System.exit(0);
    }
}
