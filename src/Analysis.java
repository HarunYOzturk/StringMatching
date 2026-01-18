//Tunahan Çoban 22050111010
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Naive extends Solution {

    static {
        SUBCLASSES.add(Naive.class);
        System.out.println("Naive registered");
    }

    public Naive() {
    }

    @Override
    public String Solve(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        for (int i = 0; i <= n - m; i++) {
            int j;
            for (j = 0; j < m; j++) {
                if (text.charAt(i + j) != pattern.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                indices.add(i);
            }
        }

        return indicesToString(indices);
    }
}

class KMP extends Solution {

    static {
        SUBCLASSES.add(KMP.class);
        System.out.println("KMP registered");
    }

    public KMP() {
    }

    @Override
    public String Solve(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        // Handle empty pattern - matches at every position
        if (m == 0) {
            for (int i = 0; i <= n; i++) {
                indices.add(i);
            }
            return indicesToString(indices);
        }

        // Compute LPS (Longest Proper Prefix which is also Suffix) array
        int[] lps = computeLPS(pattern);

        int i = 0; // index for text
        int j = 0; // index for pattern

        while (i < n) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == m) {
                indices.add(i - j);
                j = lps[j - 1];
            } else if (i < n && text.charAt(i) != pattern.charAt(j)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return indicesToString(indices);
    }

    private int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        lps[0] = 0;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}

class RabinKarp extends Solution {

    static {
        SUBCLASSES.add(RabinKarp.class);
        System.out.println("RabinKarp registered.");
    }

    public RabinKarp() {
    }

    private static final int PRIME = 101; // A prime number for hashing

    @Override
    public String Solve(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        // Handle empty pattern - matches at every position
        if (m == 0) {
            for (int i = 0; i <= n; i++) {
                indices.add(i);
            }
            return indicesToString(indices);
        }

        if (m > n) {
            return "";
        }

        int d = 256; // Number of characters in the input alphabet
        long patternHash = 0;
        long textHash = 0;
        long h = 1;

        // Calculate h = d^(m-1) % PRIME
        for (int i = 0; i < m - 1; i++) {
            h = (h * d) % PRIME;
        }

        // Calculate hash value for pattern and first window of text
        for (int i = 0; i < m; i++) {
            patternHash = (d * patternHash + pattern.charAt(i)) % PRIME;
            textHash = (d * textHash + text.charAt(i)) % PRIME;
        }

        // Slide the pattern over text one by one
        for (int i = 0; i <= n - m; i++) {
            // Check if hash values match
            if (patternHash == textHash) {
                // Check characters one by one
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    indices.add(i);
                }
            }

            // Calculate hash value for next window
            if (i < n - m) {
                textHash = (d * (textHash - text.charAt(i) * h) + text.charAt(i + m)) % PRIME;

                // Convert negative hash to positive
                if (textHash < 0) {
                    textHash = textHash + PRIME;
                }
            }
        }

        return indicesToString(indices);
    }
}

/**
 * TODO: Implement Boyer-Moore algorithm This is a homework assignment for
 * students
 */
class BoyerMoore extends Solution {

    static {
        SUBCLASSES.add(BoyerMoore.class);
        System.out.println("BoyerMoore registered");
    }
    private int[] badChar = new int[65536];

    public BoyerMoore() {
    }

    @Override
    public String Solve(String text, String pattern) {
        int n = text.length();
        List<Integer> indices = new ArrayList<>();
        int m = pattern.length();

        Arrays.fill(badChar, -1);

        for (int i = 0; i < m; i++) {
            badChar[pattern.charAt(i)] = i;
        }

        int shift = 0;

        while (shift <= (n - m)) {
            int j = m - 1;
            while (j >= 0 && pattern.charAt(j) == text.charAt(shift + j)) {
                j--;
            }

            if (j < 0) {

                indices.add(shift);

                if (shift + m < n) {
                    char nextChar = text.charAt(shift + m);
                    int badCharIndex = badChar[nextChar];
                    shift += m - badCharIndex;
                } else {
                    shift += 1;
                }

            } else {
                char mismatchChar = text.charAt(shift + j);
                int badCharIndex = badChar[mismatchChar];
                shift += Math.max(1, j - badCharIndex);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indices.size(); i++) {
            sb.append(indices.get(i));
            if (i < indices.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
}

/**
 * TODO: Implement your own creative string matching algorithm This is a
 * homework assignment for students Be creative! Try to make it efficient for
 * specific cases
 */
class GoCrazy extends Solution {

    static {
        SUBCLASSES.add(GoCrazy.class);
        System.out.println("GoCrazy registered");
    }

    public GoCrazy() {
    }

    @Override
    public String Solve(String text, String pattern) {
        int n = text.length();
        int m = pattern.length();
        List<Integer> indices = new ArrayList<>();

        if (m > n) {
            return "";
        }

        if (m <= 2) {
            for (int i = 0; i <= n - m; i++) {
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false;
                        break;
                    }
                }
                if (match) {
                    indices.add(i);
                }
            }
            return indicesToString(indices);
        } else {
            int[] shifts = new int[256];
            Arrays.fill(shifts, m + 1); 

            for (int i = 0; i < m; i++) {
                char c = pattern.charAt(i);
                if (c < 256) {
                    shifts[c] = m - i;
                }
            }

            int s = 0;
            while (s <= n - m) {
                // RAITA FILTRELEME
                // Önce en uç noktalara (Son, İlk, Orta) bakarak %90 elemeyi yap
                char lastCharPattern = pattern.charAt(m - 1);
                char firstCharPattern = pattern.charAt(0);
                char midCharPattern = pattern.charAt(m / 2);

                char lastCharText = text.charAt(s + m - 1);
                char firstCharText = text.charAt(s);
                char midCharText = text.charAt(s + m / 2);

                if (lastCharPattern == lastCharText && firstCharPattern == firstCharText && midCharPattern == midCharText) {

                    int i = 1;
                    while (i < m - 1 && pattern.charAt(i) == text.charAt(s + i)) {
                        i++;
                    }
                    if (i == m - 1) {
                        indices.add(s);
                    }
                }

                if (s + m < n) {
                    char nextChar = text.charAt(s + m);
                    int jump = (nextChar < 256) ? shifts[nextChar] : (m + 1);
                    s += jump;
                } else {
                    break;
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < indices.size(); k++) {
            sb.append(indices.get(k));
            if (k < indices.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
}