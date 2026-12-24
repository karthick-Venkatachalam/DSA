class Solution {
    public int maxSubArray(int[] nums) {
     int maxsum=nums[0];
     int currentsum=nums[0];
     for(int i=1;i<nums.length;i++)
     {
        int extend=currentsum+nums[i];
        int restart=nums[i];
        currentsum=Math.max(extend,restart);
        maxsum=Math.max(currentsum,maxsum);
     }
     return maxsum;
}
}