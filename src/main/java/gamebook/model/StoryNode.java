package gamebook.model;

import java.util.List;

public class StoryNode {
    private final String text;
    private final List<StoryNode> choices;

    public StoryNode(String text, List<StoryNode> choices) {
        this.text = text;
        this.choices = choices;
    }

    public String getText() {
        return text;
    }

    public List<StoryNode> getChoices() {
        return choices;
    }
}
