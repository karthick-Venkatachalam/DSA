class Solution {
    public boolean isFascinating(int n) {
        String s = String.valueOf(n);
        String s2=String.valueOf(n*2);
        String s3=String.valueOf(n*3);
        String ans=s+s2+s3;
        System.out.println(ans);
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<ans.length();i++)
        {
            map.put((int)ans.charAt(i)-'0',map.getOrDefault(ans.charAt(i)-'0',0)+1);
        }
        System.out.println(map);
        int count=0;
        for(int i=1;i<=9;i++)
        {
            if(map.containsKey(i))
            {
            if(map.get(i)==1)
            {
                count++;
            }
        }
        }
      return count==9;
    }
}