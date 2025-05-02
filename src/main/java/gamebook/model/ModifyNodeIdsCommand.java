package gamebook.model;

import java.util.HashMap;
import java.util.Map;

public class ModifyNodeIdsCommand implements Command {
    private final Story story;
    private final int from;
    private final int to;
    private final int diff;

    private final Map<Integer, Integer> newIdMap = new HashMap<>();

    public ModifyNodeIdsCommand(Story story, int from, int to, int diff) {
        this.story = story;
        this.from = from;
        this.to = to;
        this.diff = diff;
    }

    @Override
    public void execute() {
        // Étape 1 : vérifier conflits
        System.out.println("==== Mapping prévu des IDs (avant décalage) ====");
        for (int i = from; i <= to; i++) {
            if (!story.hasNode(i)) {
                System.err.println("Warning: node ID " + i + " does not exist and will be skipped.");
                continue;
            }
        
            int newId = i + diff;
            if (story.hasNode(newId) && !isInRange(newId)) {
                throw new IllegalStateException("Conflict: node ID " + newId + " already exists.");
            }
            newIdMap.put(i, newId);
            System.out.println("Node " + i + " -> " + newId);
        }
        
    
        // Étape 2 : créer copie des nodes avec nouvel ID
        Map<Integer, Node> newNodes = new HashMap<>();
        for (int oldId : newIdMap.keySet()) {
            Node oldNode = story.getNode(oldId);
            if (oldNode == null) {
                return;
            }
    
            Node newNode = oldNode.deepCopy();
            newNode.setId(newIdMap.get(oldId));
            newNodes.put(newNode.getId(), newNode);
        }
    
        // Étape 3 : mettre à jour les actions de tous les nodes
        for (Node node : story.getNodes().values()) {
            for (Action action : node.getChoices()) {
                if (newIdMap.containsKey(action.getTargetId())) {
                    action.setTargetId(newIdMap.get(action.getTargetId()));
                }
            }
        }
    
        // Étape 4 : supprimer les anciens nodes et ajouter les nouveaux
        for (int oldId : newIdMap.keySet()) {
            story.removeNode(oldId);
        }
        for (Node node : newNodes.values()) {
            story.addNode(node);
        }
    
        // Étape 5 : mise à jour du startId
        if (newIdMap.containsKey(story.getStartId())) {
            story.setStartId(newIdMap.get(story.getStartId()));
        }
    
        // Affichage final
        System.out.println("==== Mapping final appliqué (nœuds insérés) ====");
        for (Map.Entry<Integer, Node> entry : newNodes.entrySet()) {
            System.out.println("Node " + (entry.getValue().getId()) + " inséré.");
        }
    }
    

    private boolean isInRange(int id) {
        return id >= from && id <= to;
    }

    // @Override
    // public void redo() {
    //     execute();
    // }

    @Override
    public String getDescription() {
        return "Modify node IDs from " + from + " to " + to + " by " + diff;
    }

    @Override
    public String getReplayData() {
        return "modifyNodeIds " + from + " " + to + " " + diff;
    }
}
