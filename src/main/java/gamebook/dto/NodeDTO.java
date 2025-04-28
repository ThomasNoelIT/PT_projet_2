package gamebook.dto;

import java.util.List;

import gamebook.error.IllegalArgumentException;

public class NodeDTO {
    private final int id;
    private final String text;
    private final List<String> choices;

    public NodeDTO(int id, String text, List<String> choices) {
        if (text == null || text.isEmpty()) {
            throw IllegalArgumentException.nullOrEmptyNodeText();
        }
        if (choices == null) {
            throw IllegalArgumentException.nullChoicesList();
        }
        if (choices.contains(null)) {
            throw IllegalArgumentException.nullChoiceInList();
        }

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
