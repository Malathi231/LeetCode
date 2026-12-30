class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) { // Fixed: added () to length
            return "";
        }

        int left = 0;
        int minlen = Integer.MAX_VALUE;
        int start = 0;
        int match = 0;

        int[] win_freq = new int[128];
        int[] req_freq = new int[128];

        for (int i = 0; i < t.length(); i++) {
            req_freq[t.charAt(i)]++; 
        }

        for (int r = 0; r < s.length(); r++) {
            char ch = s.charAt(r);
            win_freq[ch]++;

            if (win_freq[ch] <= req_freq[ch]) {
                match++;
            }

            while (match == t.length()) {
                int len = r - left + 1; 
                if (minlen > len) {
                    minlen = len;
                    start = left;
                }

                char leftChar = s.charAt(left); 
                win_freq[leftChar]--;

                if (win_freq[leftChar] < req_freq[leftChar]) {
                    match--;
                }
                left++;
            }
        }

        if (minlen == Integer.MAX_VALUE) { // Fixed: Interger -> Integer
            return "";
        }

        return s.substring(start, start + minlen);
    }
}
