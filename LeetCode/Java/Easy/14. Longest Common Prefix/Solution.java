class Solution {
    public String longestCommonPrefix(String[] strs) {
        String ans="";
        if(strs.length==1)
        {
            return  strs[0];//first string\\ strs---return it is array of string  ||different data type return is string not an array
        }
        for(int i=0;i<strs[0].length();i++)//Trasevering the first string upto end 
        {
            char ch=strs[0].charAt(i);//stroing the charcter
            for(int j=1;j<strs.length;j++)//trasversinh the entire string of two and three
            {
                if(ch==strs[j].charAt(i)){//checking the char with the string of second and third with same index i--here is the same index of the char in the first string 
                   continue; // if 
                }
                else if(ch!=strs[j].charAt(i))//if mismatch the charcters return the string imediately 
                {
                    return strs[0].substring(0,i);
                }
            }
        }
        return "";
    }
}