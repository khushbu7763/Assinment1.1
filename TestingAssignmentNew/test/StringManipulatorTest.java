import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringManipulatorTest {

    StringManipulator sm = new StringManipulator();

    @Test
    void testConcatenate() {
        assertEquals("HelloWorld",
                sm.concatenate("Hello", "World"));
        assertEquals("Hello",
                sm.concatenate("Hello", ""));
    }

    @Test
    void testFindLength() {
        assertEquals(5, sm.findLength("Hello"));
        assertEquals(0, sm.findLength(""));
    }

    @Test
    void testConvertToUpperCase() {
        assertEquals("HELLO",
                sm.convertToUpperCase("hello"));
        assertEquals("JAVA",
                sm.convertToUpperCase("Java"));
    }

    @Test
    void testConvertToLowerCase() {
        assertEquals("hello",
                sm.convertToLowerCase("HELLO"));
        assertEquals("java",
                sm.convertToLowerCase("Java"));
    }

    @Test
    void testContainsSubstring() {
        assertTrue(sm.containsSubstring("Hello World", "World"));
        assertFalse(sm.containsSubstring("Hello World", "Java"));
    }
}