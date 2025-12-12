/**
 * PreAnalysis interface for students to implement their algorithm selection logic
 * 
 * Students should analyze the characteristics of the text and pattern to determine
 * which algorithm would be most efficient for the given input.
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
     * @return The name of the algorithm to use (e.g., "Naive", "KMP", "RabinKarp", "BoyerMoore", "GoCrazy")
     *         Return null if you want to skip pre-analysis and run all algorithms
     * 
     * Tips for students:
     * - Consider the length of the text and pattern
     * - Consider the characteristics of the pattern (repeating characters, etc.)
     * - Consider the alphabet size
     * - Think about which algorithm performs best in different scenarios
     */
    public abstract String chooseAlgorithm(String text, String pattern);
    
    /**
     * Get a description of your analysis strategy
     * This will be displayed in the output
     */
    public abstract String getStrategyDescription();

    protected abstract void runAnalysis(String text, String pattern);
}


/**
 * Default implementation that students should modify
 * This is where students write their pre-analysis logic
 */

class StudentPreAnalysis extends PreAnalysis {

    @Override
    public String chooseAlgorithm(String text, String pattern) {

        if (text == null || pattern == null) return null;

        int n = text.length();
        int m = pattern.length();

        // 1) Trivial cases
        if (m == 0 || m > n) return "Naive";
        if (m <= 3) return "Naive";

        // 2) Strong repetition → KMP
        if (hasRepeatingStructure(pattern)) {
            return "KMP";
        }

        // 3) Very long text, avoid naive worst-case
        if (n > 3000 && m < 20) {
            return "GoCrazy";
        }

        // 4) Long and diverse pattern on large text → Boyer-Moore
        if (m >= 20 && n > 1000 && alphabetSize(pattern) > m / 2) {
            return "BoyerMoore";
        }

        // 5) Large text + medium pattern → Rabin-Karp
        if (n > 2000 && m >= 8 && alphabetSize(pattern) < 40) {
            return "RabinKarp";
        }

        // 6) Small text → minimal overhead
        if (n <= 800) {
            return "Naive";
        }

        // 7) Fallback
        return "Naive";
    }

    private boolean hasRepeatingStructure(String p) {
        if (p.length() < 4) return false;

        char first = p.charAt(0);
        int repeat = 0;

        for (int i = 0; i < Math.min(p.length(), 10); i++) {
            if (p.charAt(i) == first) repeat++;
        }

        if (repeat >= 3) return true;

        int half = p.length() / 2;
        return p.substring(0, half).equals(p.substring(half));
    }

    private int alphabetSize(String s) {
        java.util.HashSet<Character> set = new java.util.HashSet<>();
        for (char c : s.toCharArray()) set.add(c);
        return set.size();
    }

    @Override
    public String getStrategyDescription() {
        return "Heuristic-based pre-analysis using pattern repetition, text size, pattern length, and alphabet diversity. Selects KMP for repetitive patterns, Boyer-Moore for long diverse patterns on large texts, Rabin-Karp for large texts with medium patterns, GoCrazy to avoid worst-case naive behavior, and Naive for small inputs.";
    }

    @Override
    protected void runAnalysis(String text, String pattern) {
        // Not used by grading system
    }
}


/**
 * Example implementation showing how pre-analysis could work
 * This is for demonstration purposes
 */
class ExamplePreAnalysis extends PreAnalysis {

    @Override
    public String chooseAlgorithm(String text, String pattern) {
        int textLen = text.length();
        int patternLen = pattern.length();

        // Simple heuristic example
        if (patternLen <= 3) {
            return "Naive"; // For very short patterns, naive is often fastest
        } else if (hasRepeatingPrefix(pattern)) {
            return "KMP"; // KMP is good for patterns with repeating prefixes
        } else if (patternLen > 10 && textLen > 1000) {
            return "RabinKarp"; // RabinKarp can be good for long patterns in long texts
        } else {
            return "Naive"; // Default to naive for other cases
        }
    }

    private boolean hasRepeatingPrefix(String pattern) {
        if (pattern.length() < 2) return false;

        // Check if first character repeats
        char first = pattern.charAt(0);
        int count = 0;
        for (int i = 0; i < Math.min(pattern.length(), 5); i++) {
            if (pattern.charAt(i) == first) count++;
        }
        return count >= 3;
    }

    @Override
    public String getStrategyDescription() {
        return "Example strategy: Choose based on pattern length and characteristics";
    }

    @Override
    protected void runAnalysis(String text, String pattern) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'runAnalysis'");
    }
}

/**
 * Instructor's pre-analysis implementation (for testing purposes only)
 * Students should NOT modify this class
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

    @Override
    protected void runAnalysis(String text, String pattern) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'runAnalysis'");
    }
}
