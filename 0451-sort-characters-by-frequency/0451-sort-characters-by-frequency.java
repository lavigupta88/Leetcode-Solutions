
import java.util.*;

class Pair {
    int freq;
    char ch;

    Pair(int freq, char ch) {
        this.freq = freq;
        this.ch = ch;
    }
}

class Solution {
    public String frequencySort(String s) {

        Pair[] freq = new Pair[128];

        // Initialize frequency array
        for (int i = 0; i < 128; i++) {
            freq[i] = new Pair(0, (char)i);
        }

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch].freq++;
        }

        // Sort by frequency (descending)
        // If frequency is equal, sort alphabetically
        Arrays.sort(freq, (p1, p2) -> {
            if (p1.freq != p2.freq) {
                return p2.freq - p1.freq;
            }
            return p1.ch - p2.ch;
        });

        // Build result
        StringBuilder result = new StringBuilder();

        for (Pair p : freq) {
            if (p.freq > 0) {
                for (int i = 0; i < p.freq; i++) {
                    result.append(p.ch);
                }
            }
        }

        return result.toString();
    }
}
