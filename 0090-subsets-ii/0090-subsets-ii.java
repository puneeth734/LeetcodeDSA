
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        Arrays.sort(nums);

        backtrack(0, nums, current, ans);

        return ans;
    }

    private void backtrack(int start, int[] nums,List<Integer> current,List<List<Integer>> ans) {

        ans.add(new ArrayList<>(current));

        for (int i = start; i < nums.length; i++) {

            if (i > start && nums[i] == nums[i - 1]) {
                continue;
            }
            current.add(nums[i]);

            backtrack(i + 1, nums, current, ans);

            current.remove(current.size() - 1);
        }
    }
}
