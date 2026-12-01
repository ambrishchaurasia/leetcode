class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        //beyond the brute force
        //idea is to calculate the number of ugly numbers before a value 'x' then serach the min posssible value of x such that f(x)>=n
        int l=1;
        int r=2000000000;

        while(l<r)
        {
            int mid=l+(r-l)/2;
            if(check(mid,a,b,c)>=n)
            r=mid;
            else
            l=mid+1;
        }
        return r;

    }
    int check(int mid,int a,int b,int c)
    {
        int ad=(int)Math.floor(mid/a);
        int bd=(int)Math.floor(mid/b);
        int cd=(int)Math.floor(mid/c);

        long ab_lcm=lcm(a,b);
        long ac_lcm=lcm(a,c);
        long bc_lcm=lcm(b,c);

        int abd=(int)Math.floor(mid/ab_lcm);
        int acd=(int)Math.floor(mid/ac_lcm);
        int bcd=(int)Math.floor(mid/bc_lcm);

        long abc_lcm=lcm(ab_lcm,c);
        int abcd=(int)Math.floor(mid/abc_lcm);

        int ans=ad+bd+cd-abd-acd-bcd+abcd;
        return ans;
    }

    long lcm(long a,long b)
    {
        if(a>b)
        {
            long c=a;
            a=b;
            b=c;
        }
        return (a*b)/gcd(a,b);
    }
    long gcd(long a,long b)
    {
        while(a!=0)
        {
            long c=b%a;
            b=a;
            a=c;
        }
        return b;
    }
}