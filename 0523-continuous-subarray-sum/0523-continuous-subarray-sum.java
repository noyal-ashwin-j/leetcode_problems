class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Set<Integer> s = new HashSet<>();
        int sum = 0;
        int pre = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (s.contains(sum % k)) {
                return true;
            }
            sum %= k;
            s.add(pre);
            pre = sum;
        }

        return false;
    }
}