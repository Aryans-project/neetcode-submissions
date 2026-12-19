class Solution {

    public int mincost(int[] cost,int min,int i)
    {
         if(i==0)
         {

            return cost[0];
         }
         if(i==1)
         {
            return cost[1];
         }

         if(i==cost.length)
         {
            return Math.min(mincost(cost,min,i-1),mincost(cost,min,i-2));
         }
         
         return cost[i]+Math.min(mincost(cost,min,i-1),mincost(cost,min,i-2));


        
    }
    public int minCostClimbingStairs(int[] cost) {

        int val=mincost(cost,0,cost.length); 

        return val;
    }
}
