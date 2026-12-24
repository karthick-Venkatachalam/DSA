class Solution {
    public int maxProduct(int[] nums) {
        int maxproduct=nums[0];
        int minproduct=nums[0];
         int currentmin=nums[0];
         int currentmax=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            int extendmin=currentmin*nums[i];
            int extendmax=currentmax*nums[i];
            int restart=nums[i];
            currentmin=Math.min(extendmin,restart);
            currentmax=Math.max(extendmax,restart);
            minproduct=Math.min(currentmin,minproduct);
            maxproduct=Math.max(currentmax,maxproduct);
        }
        return maxproduct;
    }
}