class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int totalSum = (n * (n + 1)) / 2;
        int actualSum = Arrays.stream(nums).sum();
        return totalSum - actualSum;
    }
}