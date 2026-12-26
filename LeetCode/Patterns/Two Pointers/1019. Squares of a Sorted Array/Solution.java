class Solution {
    public int[] sortedSquares(int[] nums) {
        int left =0;
        int right=nums.length-1;
        int[] arr=new int[nums.length];
        int k=nums.length-1;
        while(left<=right)
        {
            if(Math.pow(nums[right],2) >Math.pow(nums[left],2))
            {
               arr[k--]=nums[right]*nums[right];
               right--;
            }
            else if(Math.pow(nums[right],2) <Math.pow(nums[left],2))
            {
                arr[k--]=nums[left]*nums[left];
                left++;
            }
            else if(Math.pow(nums[right],2)==Math.pow(nums[left],2))
            {
                arr[k--]=nums[left]*nums[left];
                left++;
            }
            else if(left==right)
            {
             arr[k--]=(int)Math.pow(nums[left],2);
            }
            //left++;
        }
        return arr;
    }
}
       