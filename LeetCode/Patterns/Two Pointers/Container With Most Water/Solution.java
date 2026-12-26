class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=1;
        int area=0;
        int maxarea=1;
        while(left<right&& right<height.length)
        {
            if(height[left]<height[right])
            {
                right++;
                left++;
                continue;
            }
            if(height[left]==height[right])
            {
                right++;
            }
            if( right<height.length && height[left]>height[right])
            {
             area=height[right]*height[right];
             right++;
            }
            maxarea=Math.max(maxarea,area);
        }
        return maxarea;
    }
}