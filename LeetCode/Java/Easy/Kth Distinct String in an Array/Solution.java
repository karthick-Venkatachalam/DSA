class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        int distinct=0;
        for(int i=0;i<arr.length;i++)
        {
            String ab=arr[i];
         map.put(ab,map.getOrDefault(ab,0)+1);
        }
        for(String ab:arr)
        {
            if(map.get(ab)==1)
            {
                distinct++;
            }
            if(distinct==k)
            {
                return ab;
            }
        }
    return "";
}
}