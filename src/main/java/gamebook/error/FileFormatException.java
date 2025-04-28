package gamebook.error;

/**
 * Exception thrown when the story file format is invalid or cannot be parsed correctly.
 */
public class FileFormatException extends Exception {

    public FileFormatException(String message) {
        super("FileFormatException: " + message);
    }

    public FileFormatException(String message, Throwable cause) {
        super("FileFormatException: " + message, cause);
    }

    // ==== Story Title ====

    public static FileFormatException missingTitle() {
        return new FileFormatException("Missing title after ::StoryTitle block.");
    }

    public static FileFormatException emptyTitle() {
        return new FileFormatException("Story title is empty.");
    }

    // ==== Story Data ====

    public static FileFormatException emptyStory() {
        return new FileFormatException("Story data is empty.");
    }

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

    public static FileFormatException invalidNodeId(int id) {
        return new FileFormatException("Invalid node identifier: \"" + id + "\". Expected an integer.");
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

    public static FileFormatException targetIdInvalid(int targetId) {
        return new FileFormatException("Invalid target ID: " + targetId + ". Target ID must be a positive integer.");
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

    public static FileFormatException filePathError(String filePath, Throwable e) {
        return new FileFormatException("Error with file path: " + filePath + ". " + e.getMessage());
    }

    public static FileFormatException filePathError(String filePath) {
        return new FileFormatException("Error with file path: " + filePath);
    }

    public static FileFormatException standardThrowabelException(Throwable e) {
        return new FileFormatException("[FileFormatException] standardThrowabelException: " + e.getMessage());
    }
}
