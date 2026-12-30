class Solution {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int[] ans=new int[queries.length];
        int count=0;
        int index=0;
        int[] freqcount=new int[words.length];
        freqcount[0]=frequency(words[0]);
        for(int i=1;i<words.length;i++)
        {
           freqcount[i]=frequency(words[i]);
        }
        System.out.println(Arrays.toString(freqcount));
        Arrays.sort(freqcount);
         for(int i=0;i<queries.length;i++)
         {
            ans[i]=binary(freqcount,frequency(queries[i]));
         }
         return ans;
    }
    static int binary(int[] freq,int target)
    {
    int low=0;
    int high=freq.length-1;
    int count=0;
    while(low<=high)
    { 
     int mid=low+(high-low)/2;
     if(target<freq[mid])
     {  
      high = mid - 1;
     
     }
     else{     
        low=mid+1;
     }
    }
    return freq.length-low;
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