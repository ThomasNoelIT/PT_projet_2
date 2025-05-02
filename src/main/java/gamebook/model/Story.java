package gamebook.model;

import java.util.HashMap;
import java.util.Map;

public class Story {

    private String title;
    private String filePath;
    private int startId;

    private Map<Integer, Node> nodes;

    public Story(String title, int startId) {
        this.title = title;
        this.startId = startId;
        this.nodes = new HashMap<>();
    }

    // GETTERS & SETTERS
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String path) {
        this.filePath = path;
    }

    public int getStartId() {
        return startId;
    }

    public void setStartId(int startId) {
        this.startId = startId;
    }

    public Map<Integer, Node> getNodes() {
        return nodes;
    }

    public void setNodes(Map<Integer, Node> nodes) {
        this.nodes = nodes;
    }

    // MÉTHODES MÉTIER
    public Node getNode(int id) {
        return nodes.get(id);
    }

    public void addNode(Node node) {
        nodes.put(node.getId(), node);
    }

    public void removeNode(int id) {
        nodes.remove(id);
    }

    public boolean hasNode(int id) {
        return nodes.containsKey(id);
    }

    // ✅ CLONE PROFOND : utilisé pour le pattern Memento
    public Story deepCopy() {
        Story copy = new Story(this.title, this.startId);
        copy.setFilePath(this.filePath);
        for (Map.Entry<Integer, Node> entry : this.nodes.entrySet()) {
            copy.addNode(entry.getValue().deepCopy());
        }
        return copy;
    }

    // Convertit l'histoire au format mini.twee (à adapter selon format final)
    public String toFileFormat() {
        StringBuilder sb = new StringBuilder();
        sb.append(":: StoryTitle\n").append(title).append("\n");
        sb.append(":: StoryData\n").append("{ \"start\": ").append(startId).append(" }\n");

        for (Node node : nodes.values()) {
            sb.append(":: ").append(node.getId()).append("\n");
            for (String line : node.getText().split("\n")) {
                sb.append(line).append("\n");
            }
            for (Action action : node.getChoices()) {
                sb.append("[[").append(action.getText()).append("->").append(action.getTargetId()).append("]]\n");
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    public void printStory() {
        System.out.println("Title: " + title);
        System.out.println("Start ID: " + startId);
        for (Node node : nodes.values()) {
            System.out.println("Node ID: " + node.getId());
            System.out.println("Text: " + node.getText());
            for (Action action : node.getChoices()) {
                System.out.println("Action: " + action.getText() + " -> Node " + action.getTargetId());
            }
        }
    }
}
