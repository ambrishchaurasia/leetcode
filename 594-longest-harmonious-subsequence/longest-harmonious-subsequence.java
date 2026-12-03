class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int l=0;
        int r=0;
        int max=Integer.MIN_VALUE;
        while(r<nums.length)
        {
            while(r<nums.length && nums[r]-nums[l]<=1)
            r++;
            int win=r-l;
            if(nums[r-1]==nums[l])
            win=0;

            if(win>max)
            max=win;
            while(l<nums.length-1 && nums[l]==nums[l+1])
            l++;
            //new num
            ++l;
        }
        return max;
    }
}