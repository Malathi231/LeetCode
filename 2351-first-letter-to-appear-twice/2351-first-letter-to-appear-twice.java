import java.util.HashMap;

class Solution {
    public char repeatedCharacter(String s) { // 1. Removed space in method name
        HashMap<Character, Integer> hs = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            // 2. Check and return immediately on the second occurrence
            if (hs.containsKey(ch)) {
                return ch;
            }
            
            hs.put(ch, hs.getOrDefault(ch, 0) + 1); // 3. Fixed 'hm' typo to 'hs'
        }
        
        return 0;
    }
}

