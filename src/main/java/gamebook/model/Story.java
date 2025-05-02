package gamebook.model;

import java.util.HashMap;
import java.util.Map;

/**
 * The Story class represents a narrative-driven system composed of interconnected nodes.
 * It is designed to manage the structure and data of a story, including nodes, start identifiers,
 * and the ability to serialize the story into various formats.
 *
 * Each Story instance consists of:
 * - A title, which gives a name to the story.
 * - A file path, representing where the story could be saved or loaded from.
 * - A start ID, marking the starting node of the story.
 * - A collection of nodes, representing the narrative elements of the story.
 */
public class Story {

    private final String title;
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

    public Story deepCopy() {
        Story copy = new Story(this.title, this.startId);
        copy.setFilePath(this.filePath);
        for (Map.Entry<Integer, Node> entry : this.nodes.entrySet()) {
            copy.addNode(entry.getValue().deepCopy());
        }
        return copy;
    }

}
