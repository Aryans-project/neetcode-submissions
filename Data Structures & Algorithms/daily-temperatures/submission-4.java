class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> s=new Stack<>();
        int[] ans=new int[temperatures.length];

        for(int i=temperatures.length-1;i>=0;i--)
        { 

          if(s.isEmpty())
          {
            s.push(i);
            ans[i]=0;
          }    
          else
          {
              int ind=s.peek();
              int val=temperatures[ind];

              if(val>temperatures[i])
              {
                ans[i]=ind-i;
                s.push(i);
              }
              else
              {
                while(!s.isEmpty())
                {  
                    int v=s.peek();
                    int count=temperatures[v];
                    if(count>temperatures[i])
                    {
                        ans[i]=v-i;
                        s.push(i);
                        break;
                    }

                    s.pop();
                }
                if(s.empty())
                {
                    s.push(i);
                    ans[i]=0;
                }
              }

          }
          

         


        }

        return ans;
    }
}
