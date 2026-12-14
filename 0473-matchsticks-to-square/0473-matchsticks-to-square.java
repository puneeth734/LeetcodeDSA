class Solution {
    public boolean makesquare(int[] matchsticks) {
        int n = matchsticks.length;

        if (n < 4) {
            return false;
        }
        int sum = 0;
        for (int x : matchsticks) {
            sum += x;
        }
        if (sum % 4 != 0) {
            return false;
        }
        int target = sum / 4;
        Arrays.sort(matchsticks);

        if (matchsticks[n - 1] > target) {
            return false;
        }

        int[] sides = new int[4];

        return backtrack(n - 1, matchsticks, sides, target);
    }

    private boolean backtrack(int index, int[] matchsticks, int[] sides, int target) {
        if (index < 0) {
            return true;
        }

        int stick = matchsticks[index];

        for (int side = 0; side < 4; side++) {

            if (side > 0 && sides[side] == sides[side - 1]) {
                continue;
            }
            if (sides[side] + stick <= target) {

                sides[side] += stick;

                if (backtrack(index - 1, matchsticks, sides, target)) {
                    return true;
                }
                sides[side] -= stick;
            }
            if (sides[side] == 0) {
                break;
            }
        }

        return false;
    }
}