class Solution {
    public boolean isMiddleElementUnique(int[] nums) {
        int mid=nums[(nums.length-1)/2];
        for(int i=0;i<nums.length;i++)
        {
            if(i==(nums.length-1)/2)
            continue;
            else
            {
                if(nums[i]==mid)
                return false;
            }
        }
        return true;
    }
}