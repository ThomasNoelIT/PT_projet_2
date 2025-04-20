package gamebook.view;

import gamebook.controller.GameBookController;

public class Main {
    public static void main(String[] args) {
        GameBookController controller = new GameBookController();
        GameBookCLI cli = new GameBookCLI(controller);
        cli.start();
    }
}
