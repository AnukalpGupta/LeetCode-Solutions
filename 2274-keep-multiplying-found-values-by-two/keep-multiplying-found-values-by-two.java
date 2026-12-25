class Solution {
    public int findFinalValue(int[] nums, int original) {
        boolean flag = true;
        while (flag)
        {
            flag=false;
            for(int i=0;i<nums.length;i++)
            {
                if(nums[i]==original)
                {
                original=(2*original);
                flag=true;
                break;
            }
            }
        }
        return original;
    }
}