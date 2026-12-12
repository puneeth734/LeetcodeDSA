class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        int n = nums.length;
        boolean[] vis = new boolean[n];

        backtrack(nums, ans, curr, vis);

        return ans;
    }

    private void backtrack(int[] nums,List<List<Integer>> ans, List<Integer> curr,boolean[] vis){
        if (curr.size() == nums.length) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        for (int i = 0; i < nums.length; i++) {

            if (vis[i]) {
                continue;
            }

            curr.add(nums[i]);
            vis[i] = true;

            backtrack(nums, ans, curr, vis);

            curr.remove(curr.size() - 1);
            vis[i] = false;
        }
    }
}