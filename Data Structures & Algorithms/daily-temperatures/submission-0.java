class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        
        int[] ans=new int[temperatures.length];
        
        for(int i=0;i<temperatures.length-1 ;i++)
        {
            int count=0;
            for(int j=i+1;j<temperatures.length;j++)
            {
              if(temperatures[i]>temperatures[j])
              {
                count++;
              }
              if(temperatures[j]>temperatures[i])
              {
                ans[i]=count+1;
                break;
              }
            }
        }

        return ans;
    }
}
