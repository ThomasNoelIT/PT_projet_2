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

    public void setText(String text){
        this.text = text;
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
