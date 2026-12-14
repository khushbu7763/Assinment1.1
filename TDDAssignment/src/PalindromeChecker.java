import java.util.Locale;

public class PalindromeChecker {

    public boolean isPalindrome(String str) {

        // Remove spaces and punctuation
        String cleaned = str.replaceAll("[^a-zA-Z0-9]", "");

        // Ignore capitalization
        cleaned = cleaned.toLowerCase(Locale.ROOT);

        // Reverse the string
        String reversed = new StringBuilder(cleaned)
                .reverse().toString();

        // Compare both strings
        return cleaned.equals(reversed);
    }
}