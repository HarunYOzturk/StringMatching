import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Naive extends Solution {
    static {
        SUBCLASSES.add(Naive.class);
    }

    public Naive() {
        super();
    }

    @Override
    public String Solve(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        if (text == null || pattern == null) return "";
        int n = text.length();
        int m = pattern.length();
        if (m == 0) {
            for (int i = 0; i <= n; i++) indices.add(i);
            return indicesToString(indices);
        }
        if (m > n) return "";
        for (int i = 0; i <= n - m; i++) {
            if (matchesAt(text, pattern, i)) indices.add(i);
        }
        return indicesToString(indices);
    }
}

class KMP extends Solution {
    static {
        SUBCLASSES.add(KMP.class);
    }

    public KMP() {
        super();
    }

    private int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        if (m == 0) return lps;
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

    @Override
    public String Solve(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        if (text == null || pattern == null) return "";
        int n = text.length();
        int m = pattern.length();
        if (m == 0) {
            for (int i = 0; i <= n; i++) indices.add(i);
            return indicesToString(indices);
        }
        if (m > n) return "";
        int[] lps = computeLPS(pattern);
        int i = 0, j = 0;
        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++; j++;
            }
            if (j == m) {
                indices.add(i - j);
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) j = lps[j - 1];
                else i++;
            }
        }
        return indicesToString(indices);
    }
}

class RabinKarp extends Solution {
    static {
        SUBCLASSES.add(RabinKarp.class);
    }

    public RabinKarp() {
        super();
    }

    private static final int PRIME = 101;

    @Override
    public String Solve(String text, String pattern) {
        List<Integer> indices = new ArrayList<>();
        if (text == null || pattern == null) return "";
        int n = text.length();
        int m = pattern.length();
        if (m == 0) {
            for (int i = 0; i <= n; i++) indices.add(i);
            return indicesToString(indices);
        }
        if (m > n) return "";
        int d = 256;
        long patternHash = 0, textHash = 0, h = 1;
        for (int i = 0; i < m - 1; i++) h = (h * d) % PRIME;
        for (int i = 0; i < m; i++) {
            patternHash = (d * patternHash + pattern.charAt(i)) % PRIME;
            textHash = (d * textHash + text.charAt(i)) % PRIME;
        }
        for (int i = 0; i <= n - m; i++) {
            if (patternHash == textHash) {
                boolean match = true;
                for (int j = 0; j < m; j++) {
                    if (text.charAt(i + j) != pattern.charAt(j)) {
                        match = false; break;
                    }
                }
                if (match) indices.add(i);
            }
            if (i < n - m) {
                textHash = (d * (textHash - text.charAt(i) * h) + text.charAt(i + m)) % PRIME;
                if (textHash < 0) textHash += PRIME;
            }
        }
        return indicesToString(indices);
    }
}

class BoyerMoore extends Solution {

    private int[] bad;
    private int[] L;
    private int[] lps;

    public List<Integer> searchAll(String text, String pat) {

        List<Integer> res = new ArrayList<>();
        if (text == null || pat == null) return res;

        int n = text.length();
        int m = pat.length();

        if (m == 0 || m > n) return res;

        buildBadChar(pat);
        buildGoodSuffix(pat);

        int s = 0;
        while (s <= n - m) {

            int j = m - 1;

            while (j >= 0 && pat.charAt(j) == text.charAt(s + j)) {
                j--;
            }

            if (j < 0) {
                res.add(s);

                s += (m > 1) ? (m - lps[1]) : 1;

            } else {
                int bcShift = badShift(j, text.charAt(s + j));
                int gsShift = goodSuffixShift(j, m);
                s += Math.max(bcShift, gsShift);
            }
        }

        return res;
    }

    private void buildBadChar(String pat) {
        bad = new int[256];
        Arrays.fill(bad, -1);
        for (int i = 0; i < pat.length(); i++) {
            int c = pat.charAt(i);
            if (c < 256) bad[c] = i;
        }
    }

    private int badShift(int j, int ch) {
        int bc = -1;
        if (ch < 256) bc = bad[ch];
        return Math.max(1, j - bc);
    }

    private void buildGoodSuffix(String pat) {
        int m = pat.length();
        L = new int[m];
        lps = new int[m];

        int[] suff = buildSuffixes(pat);

        Arrays.fill(L, -1);
        for (int i = 0; i < m - 1; i++) {
            int j = m - suff[i] - 1;
            if (j >= 0) L[j] = i;
        }

        int longest = 0;
        for (int i = m - 1; i >= 0; i--) {
            if (suff[i] == m - i) longest = suff[i];
            lps[i] = longest;
        }
    }

    private int[] buildSuffixes(String pat) {
        int m = pat.length();
        int[] suff = new int[m];
        suff[m - 1] = m;

        int g = m - 1;
        int f = m - 1;

        for (int i = m - 2; i >= 0; i--) {
            if (i > g && suff[i + m - 1 - f] < i - g) {
                suff[i] = suff[i + m - 1 - f];
            } else {
                if (i < g) g = i;
                f = i;
                while (g >= 0 && pat.charAt(g) == pat.charAt(g + m - 1 - f)) {
                    g--;
                }
                suff[i] = f - g;
            }
        }
        return suff;
    }

    private int goodSuffixShift(int j, int m) {
        if (j == m - 1) return 1;
        if (L[j] != -1) return m - 1 - L[j];
        return m - lps[0];
    }

    @Override
    public String Solve(String text, String pattern) {
        return indicesToString(searchAll(text, pattern));
    }
}

class GoCrazy extends Solution {
    static {
        SUBCLASSES.add(GoCrazy.class);
    }

    public GoCrazy() {
        super();
    }

    @Override
    public String Solve(String text, String pattern) {
        if (text == null || pattern == null) return "";
        int n = text.length();
        int m = pattern.length();
        List<Integer> indices = new ArrayList<>();
        if (m == 0) {
            for (int i = 0; i <= n; i++) indices.add(i);
            return indicesToString(indices);
        }
        if (m > n) return "";
        int[] freq = new int[256];
        for (int i = 0; i < m; i++) {
            int c = pattern.charAt(i);
            if (c < 256) freq[c]++;
        }
        int anchor = 0;
        int minFreq = Integer.MAX_VALUE;
        for (int i = 0; i < m; i++) {
            int c = pattern.charAt(i);
            int f = c < 256 ? freq[c] : 0;
            if (f < minFreq) {
                minFreq = f;
                anchor = i;
            }
        }
        for (int i = 0; i <= n - m; i++) {
            if (text.charAt(i + anchor) != pattern.charAt(anchor)) continue;
            if (matchesAt(text, pattern, i)) indices.add(i);
        }
        return indicesToString(indices);
    }
}
