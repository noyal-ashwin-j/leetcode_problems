class Solution {
    public int splitArray(int[] nums, int k) {
        int count = 0;
        long low = Integer.MIN_VALUE;
        long high = 0;

        for (int i : nums) {
            low = Math.max(low, i);
            high += i;
        }

        while (low <= high) {
            long mid = low + (high - low) / 2;
            count = split(nums, mid);
            if (count <= k) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int) low;
    }

    public int split(int[] nums, long total) {
        int count1 = 1;
        long sum1 = 0;
        for (int k : nums) {
            if (k + sum1 <= total) {
                sum1 += k;
            } else {
                count1++;
                sum1 = k;
            }
        }
        return count1;
    }
}