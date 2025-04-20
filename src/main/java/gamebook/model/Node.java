package gamebook.model;

import java.util.ArrayList;
import java.util.List;

public class Node {
    private int id;
    private String text;
    private List<Action> choices; // Liste des choix disponibles dans ce noeud

    public Node(int id, String text) {
        this.id = id;
        this.text = text;
        this.choices = new ArrayList<>();
    }

    // Getters et setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<Action> getChoices() {
        return choices;
    }

    public void setChoices(List<Action> choices) {
        this.choices = choices;
    }

    public void addAction(Action action){
        choices.add(action);
    }

    public void updateAction(int index, Action newAction){
        if (index >= 0 && index < choices.size()){
            choices.set(index,newAction);
        }else{
            choices.add(newAction);
        }
    }


    public void removeAction(int index){
        if (index >= 0 && index < choices.size()){
            choices.remove(index);
        }
    }

    public String toFileFormat(){
        StringBuilder builder = new StringBuilder();
        builder.append(":: ").append(id).append("\n");
        builder.append(text).append("\n");
        for (Action action : choices) {
            builder.append("[[").append(action.getText())
                   .append("->").append(action.getTargetId())
                   .append("]]\n");
        }
        return builder.toString();
    }

    public Node deepCopy() {
        // Créer une nouvelle instance de Node avec la même id et texte
        Node copiedNode = new Node(this.id, this.text);
        
        // Créer une copie profonde de la liste des choix
        List<Action> copiedChoices = new ArrayList<>();
        for (Action action : this.choices) {
            copiedChoices.add(action.deepCopy());  // Copie profonde des actions
        }
        
        copiedNode.setChoices(copiedChoices);
        
        return copiedNode;
    }
}