class Solution {

    HashSet<Integer> set=new HashSet<>();

    public int check(int n)
    {
        if(n==1)
        {
            return 1;
        }
        if(set.contains(n))
        {
            return 0;
        }
        set.add(n);
        int ans=0;
        while(n>0)
        {
            int v=n%10;
            v=v*v;
            ans=ans+v;
            n=n/10;
        }
        return check(ans);
    }

    public boolean isHappy(int n) {
     int val=check(n);
     if(val==1)
     {
        return true;
     }

     return false;
    }
}
