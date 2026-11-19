class Solution {

    public int binaryserach(int[] nums,int total,int l,int r)
    {

          ArrayList<Integer> ans=new ArrayList<>();
          
          for(int i=l+1;i<r;i++)
          {
            int val=nums[i];
            if(val+total==0)
            {
                return i;
            }
             
          }     

          return -1;

    }
    public List<List<Integer>> threeSum(int[] nums) {
       
       Arrays.sort(nums);

       ArrayList<List<Integer>> fans=new ArrayList<>();
       HashSet<List<Integer>> set=new HashSet<>();
       int i=0;
       int j=nums.length-1;
    
       while(i<j)
       {

         if(i > 0 && nums[i] == nums[i-1])
         {
               i++;
               continue;
         }


          int val=nums[i]+nums[j];
          int ans=binaryserach(nums,val,i,j);
          if(ans !=-1)
          {
            ArrayList<Integer> val1=new ArrayList<>();
            val1.add(nums[i]);
            val1.add(nums[j]);
            val1.add(nums[ans]);
            if(set.add(val1))
            {
                 fans.add(val1);
            }
          
          }
          if(val>0)
          {
            j--;
          }
          else
          {
            i++;
          }
          
       }


       return fans;
    }



}
