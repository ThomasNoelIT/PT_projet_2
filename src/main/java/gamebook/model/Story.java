package gamebook.model;

import java.util.HashMap;
import java.util.Map;

public class Story {

    private String title;
    private String filePath;
    private int startId;  // Utilisation de 'int' pour correspondre à 'Node'

    // Les nœuds sont indexés par leur ID (sous forme d'entier)
    private Map<Integer, Node> nodes;

    public Story(String title, int startId) {
        this.title = title;
        this.startId = startId;
        this.nodes = new HashMap<>();
    }

    // GETTERS & SETTERS
    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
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
        this.nodes = nodes;
    }

    // MÉTHODES MÉTIER
    public Node getNode(int id) {
        return this.nodes.get(id);
    }

    public void addNode(Node node) {
        this.nodes.put(node.getId(), node);
    }

    public void removeNode(int id) {
        this.nodes.remove(id);
    }

    public boolean hasNode(int id) {
        return this.nodes.containsKey(id);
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

        // public void debugPrint() {
        //     System.out.println("=== Story Debug Print ===");
        //     System.out.println("Title: " + title);
        //     System.out.println("Start Node ID: " + startId);
        //     System.out.println("File Path: " + (filePath != null ? filePath : "N/A"));
        //     System.out.println("Total Nodes: " + nodes.size());
        //     System.out.println("-------------------------");
    
        //     for (Map.Entry<Integer, Node> entry : nodes.entrySet()) {
        //         Node node = entry.getValue();
        //         System.out.println("Node ID: " + node.getId());
        //         System.out.println("Text:");
        //         System.out.println(node.getText());
        //         if (!node.getChoices().isEmpty()) {
        //             System.out.println("Choices:");
        //             for (Action action : node.getChoices()) {
        //                 System.out.println("  - " + action.getText() + " -> " + action.getTargetId());
        //             }
        //         } else {
        //             System.out.println("No choices.");
        //         }
        //         System.out.println("-------------------------");
        //     }
        // }

        public void printStory() {
            System.out.println("Story Title: " + title);
            System.out.println("Start ID: " + startId);
            for (Map.Entry<Integer, Node> entry : nodes.entrySet()) {
                Node node = entry.getValue();
                System.out.println("Node ID: " + node.getId());
                System.out.println("Text:\n" + node.getText());
                for (Action action : node.getChoices()) {
                    System.out.println(" - Choice: " + action.getText() + " -> " + action.getTargetId());
                }
                System.out.println("----------");
            }
        }
        
    
}
