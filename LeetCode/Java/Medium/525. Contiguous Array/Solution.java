class Solution {
    public int findMaxLength(int[] nums) {
        int prefixsum=0;
        int maxlen=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        prefixsum=0;
        map.put(0,-1);//Prefixsumoccurs before index 0;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                prefixsum-=1;
            }
            if(nums[i]==1)
            {
                prefixsum+=1;
            }
            if(map.containsKey(prefixsum))
            {
                maxlen=Math.max(maxlen,i-map.get(prefixsum));
            }
            map.putIfAbsent(prefixsum,i);
        }
        return maxlen;
    }
}