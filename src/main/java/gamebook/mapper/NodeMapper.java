package gamebook.mapper;

import gamebook.dto.NodeDTO;
import gamebook.model.Action;
import gamebook.model.Node;

import java.util.List;
import java.util.stream.Collectors;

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
