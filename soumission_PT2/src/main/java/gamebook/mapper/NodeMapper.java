package gamebook.mapper;

import gamebook.dto.NodeDTO;
import gamebook.model.Action;
import gamebook.model.Node;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Utility class for mapping Node objects to their Data Transfer Object (DTO) representation.
 * The class provides methods to transform domain models into lightweight DTOs for easier
 * interaction and representation, particularly suitable for external layers such as controllers or views.
 */
public class NodeMapper {

    public static NodeDTO toDTO(Node node) {
        List<String> formattedChoices = node.getChoices().stream()
            .map(NodeMapper::formatAction)
            .collect(Collectors.toList());

        return new NodeDTO(node.getId(), node.getText(), formattedChoices);
    }

    private static String formatAction(Action action) {
        return action.getText() + " (-> Node " + action.getTargetId() + ")";
    }
}
