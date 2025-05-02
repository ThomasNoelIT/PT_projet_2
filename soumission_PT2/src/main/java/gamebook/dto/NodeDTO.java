package gamebook.dto;

import java.util.List;

/**
 * Represents a Data Transfer Object (DTO) for a single node in a game book.
 * This class encapsulates the state of a node, including its identifier, main text content,
 * and a list of choices or actions available for the node.
 *
 * Instances of this class are immutable and serve as lightweight representations
 * of nodes, primarily for communication between different parts of the application
 * (e.g., between a controller and the view layer).
 */
public class NodeDTO {
    private final int id;
    private final String text;
    private final List<String> choices;

    public NodeDTO(int id, String text, List<String> choices) {
        this.id = id;
        this.text = text;
        this.choices = choices;
    }

    public int getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public List<String> getChoices() {
        return choices;
    }
}
