class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        boolean[] vis = new boolean[nums.length];
        Arrays.sort(nums);

        backtrack(nums, ans, curr, vis);
        return ans;
    }

    private void backtrack(int[] nums, List<List<Integer>> ans, List<Integer> curr,boolean[] vis){
        if(nums.length == curr.size()){
            ans.add(new ArrayList<>(curr));
            return;
        }

        for(int i=0; i< nums.length; i++){
            if (vis[i]) {
                continue;
            }
            if (i > 0 && nums[i] == nums[i - 1] && !vis[i - 1]) {
                continue;
            }
            vis[i] = true;
            curr.add(nums[i]);

            backtrack(nums, ans, curr, vis);

            curr.remove(curr.size()-1);
            vis[i] = false;
        }
    }
}