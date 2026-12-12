class Solution {
    public long maxProduct(int[] nums) {
        long max1=0,max2=0;
         for(int n:nums)
         {
            int val=n<0? -n:n;
            if(val<=max2)
            continue;
            if(val>max1)
            {
                max2=max1;
                max1=val;

            }
            else
            max2=val;
         }
         return max1*max2*100000L;
    }
}