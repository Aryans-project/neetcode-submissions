class Solution {
    public double myPow(double x, int n) {
       double ans=x;
       if(x==1.00)
       {
        return 1.00000;
       }

       if(n>0)
       {
           for(int i=1;i< n;i++)
       {
           ans*=x;
       } 

       }

       if(n<0)
       {
         for(int i=1;i<Math.abs(n);i++)
       {
        ans*=x;
       }
       ans=1/ans;
       }

        
       if(n==0)
       {
        return 1.00000;
       }
       
      

       return ans;
    }
}
