class Solution {
    public int longestMonotonicSubarray(int[] nums) {
        int l=1;
        int max=0;
        if(nums.length==1)
        return 1;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>nums[i-1])
            l++;
            else
            l=1;

            if(l>max)
            max=l;
        }
        l=1;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]<nums[i-1])
            l++;
            else
            l=1;

            if(l>max)
            max=l;
        }
        return max;

    }
}