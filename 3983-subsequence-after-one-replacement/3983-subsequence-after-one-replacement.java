class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0, j = 0, n = s.length();

        for (char c : t.toCharArray()) {
            if (i < n && c == s.charAt(i)) i++;
            i = Math.max(i, j + 1);
            
            if (j < n && c == s.charAt(j)) j++;
            if (i == n) return true;
        }

        return false;
    }
}