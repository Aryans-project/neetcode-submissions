class Solution {

    public int maxvalue(int [] nums ,int l,int r)
    {       

            if(l==r)
            {
                return nums[l];
            }
        
            if(r-l==1)
            {
                return Math.max(nums[l],nums[l+1]);
            }
        
        int cal1=nums[l];
        int cal2=Math.max(nums[l],nums[l+1]);
         
        for(int i=l+2;i<=r;i++)
        {   
            int temp=cal2;
            cal2=Math.max(cal2,cal1+nums[i]);
            cal1=temp;
        }

        return cal2;
    }

    public int rob(int[] nums) 
    {

        int l=nums.length;

        if(l<=2)
        {
            if(l==1)
            {
                return nums[0];
            }
            else
            {
                return Math.max(nums[0],nums[1]);
            }
        }
        return Math.max(maxvalue(nums,0,l-2),maxvalue(nums,1,l-1));
    }
}
