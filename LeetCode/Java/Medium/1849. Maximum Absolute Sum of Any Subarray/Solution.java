class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int currentmin=nums[0];
        int currentmax=nums[0];
        int maxsum=nums[0];
        int minsum=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            int extendmin=currentmin+nums[i];
            int extendmax=currentmax+nums[i];
            int restart=nums[i];
            currentmin=Math.min(extendmin,restart);
            currentmax=Math.max(extendmax,restart);
            maxsum=Math.max(maxsum,currentmax);
            minsum=Math.min(minsum,currentmin);
        }
        return Math.max(maxsum,Math.abs(minsum));
    }
}