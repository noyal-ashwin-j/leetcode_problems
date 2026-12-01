import java.util.Arrays;

class Solution {
    public int numSubseq(int[] nums, int target) {
        int mod = 1_000_000_007;
        int n = nums.length;

        Arrays.sort(nums);

        int[] pow2 = new int[n];
        pow2[0] = 1;
        for (int k = 1; k < n; k++) {
            pow2[k] = (pow2[k - 1] * 2) % mod;
        }

        int i = 0;
        int j = n - 1;
        int count = 0;

        while (i <= j) {
            if (nums[i] + nums[j] <= target) {
                count = (count + pow2[j - i]) % mod;
                i++;
            } else {
                j--;
            }
        }

        return count;
    }
}