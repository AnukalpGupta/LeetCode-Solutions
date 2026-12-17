class Solution {
    public int countAsterisks(String s) {
        int count =0;
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='|')
            {
                for(int j=i+1;j<s.length();j++)
                {
                    if(s.charAt(j)!='|')
                    continue;
                    else
                    {
                        i=j;
                        break;
                    }
                }
            }
            if(s.charAt(i)=='*')
            count++;
        }
        return count;
    }
}