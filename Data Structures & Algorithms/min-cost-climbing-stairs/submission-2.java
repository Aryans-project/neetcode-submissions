class Solution {

    public int mincost(int[] cost,int[] min,int i)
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

         if(min[i]!=-1)
         {
            return min[i];
         }
         
         min[i]= cost[i]+Math.min(mincost(cost,min,i-1),mincost(cost,min,i-2));

        return min[i];
        
    }
    public int minCostClimbingStairs(int[] cost) {

        int[] min=new int[cost.length]; 
        Arrays.fill(min,-1);
        int val=mincost(cost,min,cost.length); 

        return val;
    }
}
