
class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {

        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();

        combination(0, nums, target, ans, curr);

        return ans;
    }

    private void combination(int index, int[] nums, int target,List<List<Integer>> ans,
List<Integer> curr) {

        if (target == 0) {
            ans.add(new ArrayList<>(curr));
            return;
        }

        if (index == nums.length) {
            return;
        }

        if (nums[index] <= target) {
            curr.add(nums[index]);

            combination(index, nums, target - nums[index], ans, curr);

            curr.remove(curr.size() - 1);
        }

        combination(index + 1, nums, target, ans, curr);
    }
}
