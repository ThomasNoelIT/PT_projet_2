package gamebook.model;

public interface Command {
    // Méthode pour exécuter la commande
    void execute();

    // Méthode pour refaire la commande
    // void redo();

    String getDescription();

    String getReplayData();
}

