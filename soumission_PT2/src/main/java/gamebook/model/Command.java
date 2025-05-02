package gamebook.model;

/**
 * Represents a command that can be executed within an application.
 * Provides a structure for encapsulating operations and their corresponding metadata.
 */
public interface Command {

    void execute();

    String getDescription();

    String getReplayData();
}

