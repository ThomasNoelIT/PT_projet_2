package gamebook;

import gamebook.controller.GameController;

public class Main {
    public static void main(String[] args) {
        String storyFilePath;

        if (args.length > 0) {
            storyFilePath = args[0];
        } else {
            // Chemin par défaut ou invite utilisateur si tu préfères
            storyFilePath = "stories/my_story.txt";
        }

        GameController controller = new GameController(storyFilePath);
        controller.startGame();
    }
}

