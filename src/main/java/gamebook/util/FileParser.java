package gamebook.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import gamebook.error.CommandExecutionException;
import gamebook.error.FileFormatException;
import gamebook.model.Action;
import gamebook.model.Node;
import gamebook.model.Story;

public class FileParser {

    public static Story parseFile(String filePath) throws IOException {
        Map<Integer, Node> nodes = new HashMap<>();
        String title = "Untitled Story";
        int startId = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int currentNodeId = -1;
            StringBuilder currentText = new StringBuilder();
            List<Action> currentActions = new ArrayList<>();

            Pattern actionPattern = Pattern.compile("\\[\\[(.*?)\\s*->\\s*(\\d+)\\]\\]");

            while ((line = reader.readLine()) != null) {
                line = line.trim();

                if (line.startsWith("::")) {
                    // Sauvegarde du bloc précédent
                    if (currentNodeId != -1) {
                        Node node = new Node(currentNodeId, currentText.toString().trim());
                        node.setChoices(currentActions);
                        nodes.put(currentNodeId, node);
                        currentText = new StringBuilder();
                        currentActions = new ArrayList<>();
                        currentNodeId = -1;
                    }

                    String header = line.substring(2).trim();

                    if (header.equalsIgnoreCase("StoryTitle")) {
                        String titleLine = reader.readLine();
                        if (titleLine != null && !titleLine.trim().isEmpty()) {
                            title = titleLine.trim();
                        } else if (titleLine == null) {
                            throw FileFormatException.missingTitle();
                        } else {
                            throw FileFormatException.emptyTitle();
                        }

                    } else if (header.equalsIgnoreCase("StoryData")) {
                        String jsonLine = reader.readLine();
                        if (jsonLine != null && jsonLine.contains("\"start\"")) {
                            try {
                                startId = Integer.parseInt(jsonLine.replaceAll("[^0-9]", ""));
                            } catch (NumberFormatException e) {
                                throw FileFormatException.invalidStartId(jsonLine);
                            }
                        } else {
                            throw FileFormatException.missingStoryData();
                        }

                    } else {
                        try {
                            currentNodeId = Integer.parseInt(header);
                            if (nodes.containsKey(currentNodeId)) {
                                throw FileFormatException.duplicateNodeId(currentNodeId);
                            }
                        } catch (NumberFormatException e) {
                            throw FileFormatException.invalidNodeId(header);
                        }
                    }

                } else {
                    Matcher matcher = actionPattern.matcher(line);
                    if (matcher.find()) {
                        matcher.reset();
                        while (matcher.find()) {
                            String actionText = matcher.group(1).trim();
                            String targetIdStr = matcher.group(2).trim();
                            try {
                                int targetId = Integer.parseInt(targetIdStr);
                                if (targetId <= 0) {
                                    throw CommandExecutionException.invalidNodeId(targetId);
                                }
                                Action newAction = new Action(actionText, targetId);
                                if (currentActions.contains(newAction)) {
                                    throw FileFormatException.duplicateAction(actionText, currentNodeId);
                                }
                                currentActions.add(newAction);
                            } catch (NumberFormatException e) {
                                throw FileFormatException.invalidActionTarget(line);
                            } catch (CommandExecutionException e) {
                                throw new CommandExecutionException("Action refers to invalid target node with ID " + targetIdStr);
                            }
                        }
                    } else {
                        currentText.append(line).append("\n");
                    }
                }
            }

            // Dernier bloc
            if (currentNodeId != -1) {
                Node node = new Node(currentNodeId, currentText.toString().trim());
                node.setChoices(currentActions);
                nodes.put(currentNodeId, node);
            }

            if (nodes.isEmpty()) {
                throw FileFormatException.emptyFile();
            }

            Story story = new Story(title, startId);
            story.setNodes(nodes);
            story.setFilePath(filePath);
            return story;
        } catch (IOException e) {
            throw FileFormatException.ioError(e.getMessage());
        } catch (FileFormatException e) {
            throw e;
        } catch (Exception e) {
            throw FileFormatException.unexpectedLineFormat(e.getMessage());
        }
    }
}
