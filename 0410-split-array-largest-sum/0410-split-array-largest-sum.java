class Solution {
    public int splitArray(int[] nums, int k) {
        return splitRange(nums, 0, nums.length - 1, k);
    }

    private int splitRange(int[] nums, int start, int end, int k) {
        // Base case 1: Only 1 subarray left -> return sum of this range
        if (k == 1) {
            int sum = 0;
            for (int i = start; i <= end; i++) sum += nums[i];
            return sum;
        }

        // Base case 2: Each remaining element gets its own subarray -> return max element
        if (end - start + 1 == k) {
            int max = 0;
            for (int i = start; i <= end; i++) max = Math.max(max, nums[i]);
            return max;
        }

        // Your binary search on the split index 'mid'
        int left = start;
        int right = end - 1;
        int bestMax = Integer.MAX_VALUE;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // Extra recursive binary searches for the left and right sides!
            // Problem: How many of the 'k' splits go to the left vs right?
            int leftSplits = Math.max(1, k / 2);
            int rightSplits = k - leftSplits;

            // Ensure both sides have enough elements for their assigned splits
            if (mid - start + 1 < leftSplits) {
                left = mid + 1;
                continue;
            }
            if (end - mid < rightSplits) {
                right = mid - 1;
                continue;
            }

            int maxLeft = splitRange(nums, start, mid, leftSplits);
            int maxRight = splitRange(nums, mid + 1, end, rightSplits);

            bestMax = Math.min(bestMax, Math.max(maxLeft, maxRight));

            // Your exact if-conditions comparing left vs right
            if (maxLeft > maxRight) {
                right = mid - 1;
            } else if (maxLeft < maxRight) {
                left = mid + 1;
            } else {
                break;
            }
        }

        return bestMax;
    }
}