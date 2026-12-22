class Solution {
    public boolean isAnagram(String s, String t) {
                if (s.length() != t.length()) return false;

        Map<Character, Integer> count = new HashMap<>();
for (char c : s.toCharArray()) {
    count.merge(c, 1, Integer::sum);
}
for (char c : t.toCharArray()) {
    Integer n = count.get(c);
    if (n == null || n == 0) return false;
    count.put(c, n - 1);
}
return true;
    }
    
}
