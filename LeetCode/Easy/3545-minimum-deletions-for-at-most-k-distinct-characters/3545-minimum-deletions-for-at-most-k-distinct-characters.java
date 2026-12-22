
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Count character frequencies
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Step 2: Count distinct characters
        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        // Step 3: Already satisfies the condition
        if (distinct <= k) {
            return 0;
        }

        // Step 4: Sort frequencies
        Arrays.sort(freq);

        // Step 5: Delete smallest frequencies
        int deletions = 0;
        int remove = distinct - k;

        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                remove--;
            }
        }

        return deletions;
    }
}
