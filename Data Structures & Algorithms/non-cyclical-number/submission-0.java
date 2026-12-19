class Solution {

    HashSet<Integer> set=new HashSet<>();

    public int check(int n)
    {

        if(set.contains(n))
        {
            return 0;
        }
          
        int ans=0;
        while(n>0)
        {
            int v=n%10;
            v=v*v;
            ans=ans+v;
            n=n/10;
        }

        if(ans==1)
        {
            return 1;
        }

        set.add(ans);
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
