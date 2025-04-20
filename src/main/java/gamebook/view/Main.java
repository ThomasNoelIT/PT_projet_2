package gamebook.view;

import gamebook.controller.GameBookController;

public class Main {
    public static void main(String[] args) {
        String storyFilePath;

        if (args.length > 0) {
            storyFilePath = args[0];
        } else {
            // Chemin par défaut ou invite utilisateur si tu préfères
            storyFilePath = "stories/my_story.txt";
        }

        GameBookController controller = new GameBookController(storyFilePath);
        controller.startGame();
    }
}

