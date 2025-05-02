package gamebook.model;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * A command that modifies the IDs of nodes in a range within a story.
 * This command shifts the node IDs by a defined difference and ensures
 * that cascading adjustments are made in case of conflicts.
 *
 * The command is executed in the following steps:
 * 1. Constructs a mapping of old IDs to new IDs recursively to handle cascading conflicts.
 * 2. Resolves potential conflicts and ensures no duplicate new IDs.
 * 3. Copies the nodes with updated IDs and adjusts all references within the story.
 * 4. Removes the original nodes and inserts newly updated nodes.
 * 5. Updates the start ID of the story if it falls within the modified ID range.
 */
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
        // System.out.println("==== Mapping prévu des IDs ====");

        Set<Integer> visited = new HashSet<>();

        // Étape 1 : construire le mapping récursif
        if (diff > 0) {
            for (int i = to; i >= from; i--) {
                if (story.hasNode(i)) {
                    computeCascadeMapping(i, diff, newIdMap, visited);
                }
            }
        } else {
            for (int i = from; i <= to; i++) {
                if (story.hasNode(i)) {
                    computeCascadeMapping(i, diff, newIdMap, visited);
                }
            }
        }

        // Vérification finale : pas de doublons
        Set<Integer> newIds = new HashSet<>();
        for (int newId : newIdMap.values()) {
            if (!newIds.add(newId)) {
                throw new IllegalStateException("Conflict: new ID " + newId + " mapped more than once.");
            }
        }

        // Affichage du mapping
        // for (Map.Entry<Integer, Integer> entry : newIdMap.entrySet()) {
        //     System.out.println("Node " + entry.getKey() + " -> " + entry.getValue());
        // }

        // Étape 3 : copier les nodes avec le nouvel ID
        Map<Integer, Node> newNodes = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : newIdMap.entrySet()) {
            int oldId = entry.getKey();
            int newId = entry.getValue();

            Node original = story.getNode(oldId);
            Node copy = new Node(original);

            copy.setId(newId); // Assure-toi que l’ID est mis à jour
            newNodes.put(newId, copy);
        }

        // Étape 4 : mettre à jour les actions des nouveaux nodes
        for (Node node : newNodes.values()) {
            for (Action action : node.getChoices()) {
                int targetId = action.getTargetId();
                if (newIdMap.containsKey(targetId)) {
                    action.setTargetId(newIdMap.get(targetId)); // Redirige vers la nouvelle ID
                }
            }
        }

        // Étape 5 : supprimer les anciens nodes et ajouter les nouveaux
        for (int oldId : newIdMap.keySet()) {
            story.removeNode(oldId); // Supprimer les anciens
        }
        for (Node node : newNodes.values()) {
            story.addNode(node); // Ajouter les nouveaux
        }

        // Étape 6 : mise à jour du startId si besoin
        int startId = story.getStartId();
        if (newIdMap.containsKey(startId)) {
            story.setStartId(newIdMap.get(startId));
        }

        System.out.println("==== Final mapping applied (nodes inserted) ====");
        for (Map.Entry<Integer, Integer> entry : newIdMap.entrySet()) {
            System.out.println("Node " + entry.getKey() + " -> " + entry.getValue());
        }

    }

    
    private void computeCascadeMapping(int id, int shift, Map<Integer, Integer> mapping, Set<Integer> visited) {
        int newId = id + shift;
    
        // Stop si déjà traité
        if (visited.contains(id)) return;
        visited.add(id);
    
        if (story.hasNode(newId) && !mapping.containsKey(newId)) {
            // Le node destination existe, il faut le décaler d'abord
            computeCascadeMapping(newId, shift, mapping, visited);
        }
    
        // Ensuite on peut mapper ce node
        mapping.put(id, newId);
    }

    @Override
    public String getDescription() {
        return "Modify node IDs from " + from + " to " + to + " by " + diff;
    }

    @Override
    public String getReplayData() {
        return "modifyNodeIds " + from + " " + to + " " + diff;
    }
}
