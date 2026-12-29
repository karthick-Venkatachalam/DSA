class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int sum = 0;
        Arrays.sort(nums);
        int closest = nums[0]+nums[1]+nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int num = nums[i];
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                sum = num + nums[right] + nums[left];
               // System.out.print(num + " " + nums[right] + " " + nums[left]);
               if(Math.abs(sum-target)<Math.abs(closest-target))
                {
                    closest=sum;
                }
                if (sum < target) {
                    left++;
                }
                else if (sum > target) {

                    right--;
                }
                else
                {
                    return sum;
                }

            }
        }
        return closest;
    }
}