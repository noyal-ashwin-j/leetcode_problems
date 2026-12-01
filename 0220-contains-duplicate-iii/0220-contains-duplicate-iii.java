import java.util.TreeSet;

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> window = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {
            long num = nums[i];
            Long floor = window.floor(num + (long) valueDiff);

            if (floor != null && floor >= num - (long) valueDiff) {
                return true;
            }

            window.add(num);

            if (window.size() > indexDiff) {
                window.remove((long) nums[i - indexDiff]);
            }
        }

        return false;
    }
}