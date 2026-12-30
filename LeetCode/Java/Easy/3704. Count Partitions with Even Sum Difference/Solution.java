class Solution {
    public int countPartitions(int[] nums) {
        int[] prefixsum = new int[nums.length];
        prefixsum[0] = nums[0];
        int count = 0;
        for (int i = 1; i < nums.length; i++) {
            prefixsum[i] = prefixsum[i - 1] + nums[i];
        }
        for (int i = 0; i < prefixsum.length-1; i++) {
            int left = prefixsum[i];
            int right = prefixsum[prefixsum.length - 1] - prefixsum[i];
            int sum = left - right;
            if (sum % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}