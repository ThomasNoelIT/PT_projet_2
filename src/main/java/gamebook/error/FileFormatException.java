package gamebook.error;

/**
 * Exception thrown when the story file format is invalid or cannot be parsed correctly.
 */
public class FileFormatException extends RuntimeException {

    public FileFormatException(String message) {
        super("File format error: " + message);
    }

    /**
     * Indicates whether the exception can be recovered from (e.g., skipping the node, prompting the user).
     */
    public boolean isRecoverable() {
        return true;
    }

    // ==== Story Title ====

    public static FileFormatException missingTitle() {
        return new FileFormatException("Missing title after ::StoryTitle block.");
    }

    public static FileFormatException emptyTitle() {
        return new FileFormatException("Story title is empty.");
    }

    // ==== Story Data ====

    public static FileFormatException missingStoryData() {
        return new FileFormatException("Missing or malformed line after ::StoryData block.");
    }

    public static FileFormatException invalidStartId(String content) {
        return new FileFormatException("Unable to parse start node ID from: \"" + content + "\".");
    }

    public static FileFormatException missingStartId() {
        return new FileFormatException("No start node ID found in ::StoryData.");
    }

    // ==== Node Blocks ====

    public static FileFormatException invalidNodeId(String header) {
        return new FileFormatException("Invalid node identifier: \"" + header + "\". Expected an integer.");
    }

    public static FileFormatException duplicateNodeId(int id) {
        return new FileFormatException("Duplicate node ID found: " + id + ".");
    }

    public static FileFormatException missingNodeText(int id) {
        return new FileFormatException("Missing node text for node ID: " + id + ".");
    }

    // ==== Actions ====

    public static FileFormatException malformedAction(String actionText) {
        return new FileFormatException("Malformed action syntax: \"" + actionText + "\". Expected format: [[Action text -> ID]].");
    }

    public static FileFormatException missingActionTarget(String actionText) {
        return new FileFormatException("Missing target node ID in action: \"" + actionText + "\".");
    }

    public static FileFormatException invalidActionTarget(String actionText) {
        return new FileFormatException("Invalid target node ID in action: \"" + actionText + "\".");
    }

    public static FileFormatException duplicateAction(String actionText, int nodeId) {
        return new FileFormatException("Duplicate action \"" + actionText + "\" found in node " + nodeId + ".");
    }

    // ==== File Structure ====

    public static FileFormatException emptyFile() {
        return new FileFormatException("The file does not contain any valid nodes.");
    }

    public static FileFormatException unknownBlock(String blockName) {
        return new FileFormatException("Unknown block type: \"" + blockName + "\".");
    }

    public static FileFormatException unexpectedEndOfFile() {
        return new FileFormatException("Unexpected end of file encountered.");
    }

    public static FileFormatException unexpectedLineFormat(String line) {
        return new FileFormatException("Unexpected line format: \"" + line + "\".");
    }

    public static FileFormatException missingRequiredBlock(String blockName) {
        return new FileFormatException("Missing required block: \"" + blockName + "\".");
    }

    // ==== Encoding / I/O ====

    public static FileFormatException unsupportedEncoding(String encoding) {
        return new FileFormatException("Unsupported file encoding: \"" + encoding + "\".");
    }

    public static FileFormatException ioError(String details) {
        return new FileFormatException("I/O error while reading the file: " + details);
    }

    public static class invalidStartId extends Exception {

        public invalidStartId(int startId) {
        }
    }
}
