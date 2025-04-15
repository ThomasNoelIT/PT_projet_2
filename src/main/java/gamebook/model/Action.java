package gamebook.model;

public class Action {
    private String text;
    private int targetId;

    public Action(String text, int targetId) {
        this.text = text;
        this.targetId = targetId;
    }

    public String getText() {
        return text;
    }

    public int getTargetId() {
        return targetId;
    }

}
