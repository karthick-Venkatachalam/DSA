class Solution {
    public int maxSubArray(int[] nums) {
     int maxi=Integer.MIN_VALUE;
     int left=0,sum=0;
     while(left<nums.length)
     {
       sum+=nums[left];
       maxi=Math.max(maxi,sum);
        if(sum<0)
       {
        sum=0;
       }
       left++;
     }
    return maxi;
    }
}