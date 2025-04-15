package gamebook.model;

import java.util.List;

public class StoryNode {
    private String id;
    private String title;
    private String text;
    private List<StoryNode> choices; // Liste des choix disponibles dans ce noeud
    private List<String> rawActions; // Actions brutes, comme des strings

    public StoryNode(String id, String title, String text, List<StoryNode> choices) {
        this.id = id;
        this.title = title;
        this.text = text;
        this.choices = choices;
    }

    // Getters et setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<StoryNode> getChoices() {
        return choices;
    }

    public void setChoices(List<StoryNode> choices) {
        this.choices = choices;
    }

    public List<String> getRawActions() {
        return rawActions;
    }

    public void setRawActions(List<String> rawActions) {
        this.rawActions = rawActions;
    }
}
