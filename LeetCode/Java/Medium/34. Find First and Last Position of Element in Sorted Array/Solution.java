class Solution {
    public int[] searchRange(int[] nums, int target) {
         int l=0;
         int r=nums.length-1;
         int first=-1;
         while(l<=r)
         {
           int mid=(l+r)/2;
            if(nums[mid]==target)
            {
                first=mid;
                r=mid-1;
            }
            else if(nums[mid]<target)
            {
                l=mid+1;
            }
            else r=mid-1;
         }
         //LAST OCCUENCE;
          int lo=0;
          r=nums.length-1;
          int last=-1;
         while(lo<=r)
         {
            int mid=(lo+r)/2;
            if(nums[mid]==target)
        {
                last=mid;
                lo=mid+1;
            }
            else if(nums[mid]<target)
            {
                lo=mid+1;
            }
            else r=mid-1;
         }
         return new int[]{ first,last};

    }
}