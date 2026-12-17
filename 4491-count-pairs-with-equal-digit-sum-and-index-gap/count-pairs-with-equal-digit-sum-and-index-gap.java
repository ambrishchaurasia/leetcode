class Solution {
    public long countPairs(int[] nums, int d) {
        
        HashMap<Integer,Integer> hs=new HashMap<>();
        HashMap<Integer,List<Integer>> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            int sum=0;
            if(hs.containsKey(nums[i]))
            {
            sum=hs.get(nums[i]);
            }
            else
            {
            sum=sumDig(nums[i]);
            hs.put(nums[i],sum);
            }
            List<Integer> arr=hm.getOrDefault(sum,new ArrayList<>());
            arr.add(i);
            hm.put(sum,arr);
        
        }
        long ans=0;
        for(Map.Entry<Integer,List<Integer>> itr:hm.entrySet())
        {
            int k=itr.getKey();
            List<Integer> v=itr.getValue();

            for(int i=0;i<v.size();i++)
            {
               int l=i;
               int r=v.size()-1;
               int idx=-1;
               while(l<=r)
               {
                int mid=l+(r-l)/2;
                if(v.get(mid)-v.get(i)>=d)
                {
                idx=mid;
                r=mid-1;
                }
                else
                l=mid+1;

               }
               if(idx!=-1)
               ans+=v.size()-idx;

            }
        }
        return ans;

    }
    int sumDig(int num)
    {
        int sum=0;
        while(num!=0)
        {
            int c=num%10;
            sum=sum+c;
            num/=10;
        }
        return sum;
        
    }
}