class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int sum = 0;
        int closest = nums[0]+nums[1]+nums[2];
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++) {
            int num = nums[i];
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                sum = num + nums[right] + nums[left];
               // System.out.print(num + " " + nums[right] + " " + nums[left]);
                if (sum < target) {
                    left++;
                }
                if (sum > target) {

                    right--;
                }
                if(Math.abs(sum-target)<Math.abs(closest-target))
                {
                    closest=sum;
                }

            }
        }
        return closest;
    }
}