package gamebook.model;

/**
 * Represents an action that links to a target node with its associated text description.
 * This is commonly used to define choices in a narrative-driven system where actions
 * connect different nodes of a story.
 */
public class Action {
    private String text;
    private int targetId;

    public Action(String text, int targetId) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Action text cannot be null or empty.");
        }
        if (targetId < 0) {
            throw new IllegalArgumentException("Target ID cannot be negative.");
        }
        this.text = text;
        this.targetId = targetId;
    }

    public String getText() {
        return text;
    }

    public int getTargetId() {
        return targetId;
    }

    public void setTargetId(int targetId){
        this.targetId = targetId;
    }

    @Override
    public String toString(){
        return "[[" + text + "->" + targetId + "]]";
    }

    public Action deepCopy() {
        return new Action(this.text, this.targetId);
    }

}
