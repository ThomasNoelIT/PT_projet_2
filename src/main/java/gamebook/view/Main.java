package gamebook.view;

import gamebook.controller.GameBookController;

/**
 * The Main class serves as the entry point for the application.
 * It initializes the necessary components and starts the command-line interface (CLI)
 * for interacting with the game book editor functionality.
 */
public class Main {

    public static void main(String[] args) {
        GameBookController controller = new GameBookController();
        GameBookCLI cli = new GameBookCLI(controller);
        cli.start();
    }
}
