package gamebook.model;

import java.util.HashMap;
import java.util.Map;

import gamebook.error.StoryValidationException;

public class Story {

    private String title;
    private String filePath;
    private int startId;
    private Map<Integer, Node> nodes;

    public Story(String title, int startId) {
        if (title == null) {
            throw StoryValidationException.malformedNode(startId);
        }
        this.title = title;
        this.startId = startId;
        this.nodes = new HashMap<>();
    }

    // GETTERS & SETTERS
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        if (title == null) {
            throw StoryValidationException.malformedNode(startId);
        }
        this.title = title;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String path) {
        this.filePath = path;
    }

    public int getStartId() {
        return this.startId;
    }

    public void setStartId(int startId) {
        this.startId = startId;
    }

    public Map<Integer, Node> getNodes() {
        return this.nodes;
    }

    public void setNodes(Map<Integer, Node> nodes) {
        if (nodes == null) {
            throw StoryValidationException.emptyStory();
        }
        this.nodes = nodes;
    }

    // MÉTHODES MÉTIER
    public Node getNode(int id) {
        Node node = this.nodes.get(id);
        if (node == null) {
            throw StoryValidationException.startNodeMissing(id);
        }
        return node;
    }

    public void addNode(Node node) {
        if (node == null) {
            throw StoryValidationException.createNodeFailed(-1); // -1 car on n'a pas d'ID
        }
        if (this.nodes.containsKey(node.getId())) {
            throw StoryValidationException.duplicateNodeId(node.getId());
        }
        this.nodes.put(node.getId(), node);
    }

    public void removeNode(int id) {
        if (!this.nodes.containsKey(id)) {
            throw StoryValidationException.startNodeMissing(id);
        }
        this.nodes.remove(id);
    }

    public boolean hasNode(int id) {
        return this.nodes.containsKey(id);
    }

    public Story deepCopy() {
        Story copy = new Story(this.title, this.startId);
        copy.setFilePath(this.filePath);
        for (Map.Entry<Integer, Node> entry : this.nodes.entrySet()) {
            Node copiedNode = entry.getValue().deepCopy();
            if (copiedNode == null) {
                throw StoryValidationException.createNodeFailed(entry.getKey());
            }
            copy.addNode(copiedNode);
        }
        return copy;
    }

    public String toFileFormat() {
        StringBuilder sb = new StringBuilder();
        sb.append(":: StoryTitle\n").append(title).append("\n");
        sb.append(":: StoryData\n").append("{ \"start\": ").append(startId).append(" }\n");

        for (Node node : nodes.values()) {
            sb.append(":: ").append(node.getId()).append("\n");

            if (node.getText() == null) {
                throw StoryValidationException.malformedNode(node.getId());
            }
            for (String line : node.getText().split("\n")) {
                sb.append(line).append("\n");
            }

            if (node.getChoices() == null) {
                throw StoryValidationException.malformedNode(node.getId());
            }
            for (Action action : node.getChoices()) {
                if (!nodes.containsKey(action.getTargetId())) {
                    throw StoryValidationException.invalidTargetId(node.getId(), action.getTargetId());
                }
                sb.append("[[").append(action.getText()).append("->").append(action.getTargetId()).append("]]\n");
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    public void printStory() {
        System.out.println("Story Title: " + title);
        System.out.println("Start ID: " + startId);
        for (Map.Entry<Integer, Node> entry : nodes.entrySet()) {
            Node node = entry.getValue();
            if (node == null) {
                throw StoryValidationException.malformedNode(entry.getKey());
            }
            System.out.println("Node ID: " + node.getId());
            System.out.println("Text:\n" + node.getText());
            for (Action action : node.getChoices()) {
                System.out.println(" - Choice: " + action.getText() + " -> " + action.getTargetId());
            }
            System.out.println("----------");
        }
    }
}
