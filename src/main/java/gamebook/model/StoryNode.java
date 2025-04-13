package gamebook.model;

import java.util.List;

public class StoryNode {
    private String text;
    private List<StoryNode> choices;

    public StoryNode(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setChoices(List<StoryNode> choices) {
        this.choices = choices;
    }

    public List<StoryNode> getChoices() {
        return choices;
    }
}
