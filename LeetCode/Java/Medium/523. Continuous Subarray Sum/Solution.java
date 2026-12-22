class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int prefix=0;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++)
        {
            prefix+=nums[i];
            int remainder=prefix%k;
            if(map.containsKey(remainder))
            {
                int length=i-map.get(remainder);
                if(length>=2)
                {
                    return true;
                }
            }
            map.putIfAbsent(remainder,i);
        }
        return false;
    }
}