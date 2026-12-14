import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

// Tests palindrome words, sentences, capitalization,
// punctuation and non-palindrome strings.
public class PalindromeCheckerTest {

    private final PalindromeChecker checker =
            new PalindromeChecker();

    @Test
    @DisplayName("Check palindrome words")
    void testPalindrome() {
        assertTrue(checker.isPalindrome("radar"));
        assertTrue(checker.isPalindrome("madam"));
    }

    @Test
    @DisplayName("Ignore spaces and punctuation")
    void testPalindromeSentence() {
        assertTrue(checker.isPalindrome(
                "A man, a plan, a canal, Panama"));
    }

    @Test
    @DisplayName("Reject non-palindrome words")
    void testNonPalindrome() {
        assertFalse(checker.isPalindrome("hello"));
        assertFalse(checker.isPalindrome("openai"));
    }

    @Test
    @DisplayName("Ignore capitalization")
    void testCapitalization() {
        assertTrue(checker.isPalindrome("RaceCar"));
    }

    @Test
    @DisplayName("Check single character")
    void testSingleCharacter() {
        assertTrue(checker.isPalindrome("a"));
    }
}