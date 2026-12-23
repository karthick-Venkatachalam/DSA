class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int currentmax=nums[0];
        int maxsum=nums[0];
        int minsum=nums[0];
        int total=nums[0];
        int currentmin=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            int extendmin=currentmin+nums[i];
            int restart=nums[i];
            int extendmax=currentmax+nums[i];
            currentmax=Math.max(extendmax,restart);
            currentmin=Math.min(extendmin,restart);
            minsum=Math.min(currentmin,minsum);
            maxsum=Math.max(currentmax,maxsum);
            total+=nums[i];
        }
        if(maxsum<0) return maxsum;
        int circularsum=total-minsum;
        return Math.max(circularsum,maxsum);
    }
}