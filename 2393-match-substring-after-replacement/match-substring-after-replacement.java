import java.util.*;
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for (char[] m : mappings) {
            map.putIfAbsent(m[0], new HashSet<>());
            map.get(m[0]).add(m[1]);
        }
        for (int i = 0; i <= s.length() - sub.length(); i++) {
            boolean flag = true;
            for (int j = 0; j < sub.length(); j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if (a != b && !map.getOrDefault(a, new HashSet<>()).contains(b)) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                return true;
            }
        }
        return false;
    }
}