package gamebook.model;

import gamebook.error.*;
import java.util.Objects;

public class Action {
    private String text;
    private int targetId;

    public Action(String text, int targetId) throws FileFormatException {
        if (text == null || text.isBlank()) {
            throw FileFormatException.malformedAction(text);
        }
        if (targetId < 0) {
            throw FileFormatException.invalidActionTarget(text); 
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

    public void setText(String text) throws FileFormatException {
        if (text == null || text.isBlank()) {
            throw FileFormatException.malformedAction(text);
        }
        this.text = text;
    }

    public void setTargetId(int targetId) throws FileFormatException {
        if (targetId < 0) {
            throw FileFormatException.targetIdInvalid(targetId);
        }
        this.targetId = targetId;
    }

    @Override
    public String toString(){
        return "[[" + text + "->" + targetId + "]]";
    }

    public Action deepCopy() throws FileFormatException {
        try {
            return new Action(this.text, this.targetId);
        } catch (FileFormatException e) {
            throw FileFormatException.malformedAction(this.text);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Action)) return false;
        Action action = (Action) o;
        return targetId == action.targetId && text.equals(action.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, targetId);
    }
}
