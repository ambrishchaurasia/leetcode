class Solution {
    public int findKthPositive(int[] arr, int k) {
        int l=0;
        int r=arr.length-1;
        while(l<=r)
        {
            int mid=(l+(r-l)/2);
             if(k>arr[mid]-mid-1)
             {
            l=mid+1;
             }
            else
            {
            r=mid-1;
            }
        }
        l--;
        if(l<0)
        return k;
    
        return arr[l]+k-(arr[l]-l-1);
    }
}