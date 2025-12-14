//Tunahan Çoban 22050111010
import java.util.HashSet;
import java.util.Set;

/**
 * PreAnalysis interface for students to implement their algorithm selection
 * logic
 *
 * Students should analyze the characteristics of the text and pattern to
 * determine which algorithm would be most efficient for the given input.
 *
 * The system will automatically use this analysis if the chooseAlgorithm method
 * returns a non-null value.
 */
public abstract class PreAnalysis {

    /**
     * Analyze the text and pattern to choose the best algorithm
     *
     * @param text The text to search in
     * @param pattern The pattern to search for
     * @return The name of the algorithm to use (e.g., "Naive", "KMP",
     * "RabinKarp", "BoyerMoore", "GoCrazy") Return null if you want to skip
     * pre-analysis and run all algorithms
     *
     * Tips for students: - Consider the length of the text and pattern -
     * Consider the characteristics of the pattern (repeating characters, etc.)
     * - Consider the alphabet size - Think about which algorithm performs best
     * in different scenarios
     */
    public abstract String chooseAlgorithm(String text, String pattern);

    /**
     * Get a description of your analysis strategy This will be displayed in the
     * output
     */
    public abstract String getStrategyDescription();
}

/**
 * Default implementation that students should modify This is where students
 * write their pre-analysis logic
 */
class StudentPreAnalysis extends PreAnalysis {

    @Override
    public String chooseAlgorithm(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();

        // 1. KISA METİNLER ve KISA DESENLER -> Naive
        // Tabloda gördük ki Naive 1-2 μs ile bitiriyor, diğerlerinin hazırlığı var.
        if (n < 512 || m <= 2) {
            return "Naive";
        }

        // 2. TEKRAR EDEN DESENLER -> KMP
        // "Alternating Pattern", "DNA Sequence" testlerini KMP kazanmış.
        if (hasRepeatingPrefix(pattern)) {
            return "KMP";
        }

        // 3. ÇOK UZUN METİNLER -> GoCrazy
        // 30 μs ile şampiyon olduğu yer.
        if (n > 10000) {
            return "GoCrazy";
        }

        // 4. KARIŞIK / ORTA HALLİ DURUMLAR -> RabinKarp
        // Tabloda RabinKarp'ın kazandığı yerlere (Worst Case Naive, KMP Advantage vb.)
        // bakarsan, kalan durumlar için en güvenli liman burası.
        return "RabinKarp";
    }

// Yardımcı metodlar (Aynı kalabilir)
    private boolean hasRepeatingPrefix(String pattern) {
        if (pattern.length() < 4) {
            return false;
        }
        return pattern.charAt(0) == pattern.charAt(1)
                || pattern.charAt(0) == pattern.charAt(2);
    }

    private boolean isSmallAlphabet(String text, int checkLength) {
        Set<Character> uniqueChars = new HashSet<>();
        int limit = Math.min(text.length(), checkLength);

        for (int i = 0; i < limit; i++) {
            uniqueChars.add(text.charAt(i));
            if (uniqueChars.size() > 10) {
                return false;
            }
        }
        return uniqueChars.size() <= 6;
    }

    @Override
    public String getStrategyDescription() {
        return "Default strategy - no pre-analysis implemented yet (students should implement this)";
    }
}

/**
 * Example implementation showing how pre-analysis could work This is for
 * demonstration purposes
 */
class ExamplePreAnalysis extends PreAnalysis {

    @Override
    public String chooseAlgorithm(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        if (n > 1000) {
            return "GoCrazy";
        }
        if (n > 800) {
            return "BoyerMoore";
        }
         if (hasRepeatingPrefix(pattern)) {
            return "KMP";
        }

        if (n < 512 || m <= 2) {
            return "Naive";
        }

        return "RabinKarp";
    }

    private boolean hasRepeatingPrefix(String pattern) {
        if (pattern.length() < 4) {
            return false;
        }
        return pattern.charAt(0) == pattern.charAt(1)
                || pattern.charAt(0) == pattern.charAt(2);
    }

    @Override
    public String getStrategyDescription() {
        return "Example strategy: Choose based on pattern length and characteristics";
    }
}

/**
 * Instructor's pre-analysis implementation (for testing purposes only) Students
 * should NOT modify this class
 */
class InstructorPreAnalysis extends PreAnalysis {

    @Override
    public String chooseAlgorithm(String text, String pattern) {
        // This is a placeholder for instructor testing
        // Students should focus on implementing StudentPreAnalysis
        return null;
    }

    @Override
    public String getStrategyDescription() {
        return "Instructor's testing implementation";
    }
}
