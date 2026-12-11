class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(candidates);

        backtrack(0, target, candidates, current, ans);

        return ans;
    }
    private void backtrack(int start, int remaining, int[] candidates, List<Integer> current,
List<List<Integer>> ans) {
        if (remaining == 0) {
            ans.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) {
                break;
            }
            current.add(candidates[i]);

            backtrack(i, remaining - candidates[i], candidates, current, ans);

            current.remove(current.size() - 1);
        }
    }
}