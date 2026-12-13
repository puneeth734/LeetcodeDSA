class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();

        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    if (j - i <= 2 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;
                    }
                }
            }
        }
        backtrack(0, s, dp, path, ans);
        return ans;
    }

    private void backtrack(int index, String s,boolean[][] dp, List<String> path,List<List<String>> ans) {

        if (index == s.length()) {
            ans.add(new ArrayList<>(path));
            return;
        }

        for (int i = index; i < s.length(); i++) {
            if (!dp[index][i]) {
                continue;
            }

            path.add(s.substring(index, i + 1));

            backtrack(i + 1, s, dp, path, ans);

            path.remove(path.size() - 1);
        }
    }
}