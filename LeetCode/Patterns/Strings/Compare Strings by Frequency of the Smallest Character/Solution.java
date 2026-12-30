class Solution {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int[] ans=new int[queries.length];
        int count=0;
        int index=0;
        for(int i=0;i<queries.length;i++)
        {
            count=0;
            for(String temp:words)
            {
             if(frequency(queries[i])<frequency(temp))
             {
                System.out.println(frequency(queries[i]));
                System.out.println(frequency(temp));
               count++;
             }
            }
            ans[index++]=count;
        }
        return ans;
    }
    static int frequency(String words)
    {
        HashMap<Character,Integer> map=new HashMap<>();
        char smallest='z';
        for(char ch:words.toCharArray())
        {
           if(ch<=smallest)
           {
            smallest=ch;
            if(map.containsKey(smallest))
            {
            map.put(smallest,map.getOrDefault(smallest,0)+1);
           }
           else
           {
            map.clear();
            map.put(smallest,1);
           }
           }
        }
        return map.get(smallest);
    }
}