package gamebook.model;

import gamebook.error.FileFormatException;
import gamebook.model.Action;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ActionTest {

    @Test
    void testConstructor_ValidInput() throws FileFormatException {
        Action action = new Action("Go to the castle", 42);
        assertEquals("Go to the castle", action.getText());
        assertEquals(42, action.getTargetId());
    }

    @Test
    void testConstructor_NullText() {
        Exception e = assertThrows(FileFormatException.class, () -> new Action(null, 5));
        assertTrue(e.getMessage().contains("Malformed action"));
    }

    @Test
    void testConstructor_BlankText() {
        Exception e = assertThrows(FileFormatException.class, () -> new Action("   ", 5));
        assertTrue(e.getMessage().contains("Malformed action"));
    }

    @Test
    void testConstructor_NegativeTargetId() {
        Exception e = assertThrows(FileFormatException.class, () -> new Action("Enter cave", -1));
        assertTrue(e.getMessage().contains("Invalid target node ID"));
    }

    @Test
    void testSetText_Valid() throws FileFormatException {
        Action action = new Action("Start", 1);
        action.setText("Updated");
        assertEquals("Updated", action.getText());
    }

    @Test
    void testSetText_Null() throws FileFormatException{
        Action action = new Action("Start", 1);
        Exception e = assertThrows(FileFormatException.class, () -> action.setText(null));
        assertTrue(e.getMessage().contains("Malformed action"));
    }

    @Test
    void testSetText_Blank() throws FileFormatException{
        Action action = new Action("Start", 1);
        Exception e = assertThrows(FileFormatException.class, () -> action.setText("   "));
        assertTrue(e.getMessage().contains("Malformed action"));
    }

    @Test
    void testSetTargetId_Valid() throws FileFormatException {
        Action action = new Action("Start", 1);
        action.setTargetId(10);
        assertEquals(10, action.getTargetId());
    }

    @Test
    void testSetTargetId_Negative() throws FileFormatException {
        Action action = new Action("Start", 1);
        FileFormatException e = assertThrows(FileFormatException.class, () -> action.setTargetId(-5));
        assertTrue(e.getMessage().contains("Invalid target ID"));
        assertTrue(e.getMessage().contains("must be a positive integer"));
    }
    

    @Test
    void testToStringFormat() throws FileFormatException {
        Action action = new Action("Go", 3);
        assertEquals("[[Go->3]]", action.toString());
    }

    @Test
    void testDeepCopyCreatesNewObject() throws FileFormatException{
        Action original = new Action("Explore", 9);
        Action copy = original.deepCopy();

        assertNotSame(original, copy);
        assertEquals(original, copy);
    }

    @Test
    void testDeepCopy() throws FileFormatException {
        Action original = new Action("Attack", 7);
        Action copy = original.deepCopy();

        assertEquals(original, copy);
        assertNotSame(original, copy);
    }

    @Test
    void testConstructor_EmptyText() {
        Exception e = assertThrows(FileFormatException.class, () -> new Action("   ", 1));
        assertTrue(e.getMessage().contains("Malformed action syntax"));
    }

}
