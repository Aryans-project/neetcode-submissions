class Solution {

    public int value(int[] nums,int[] cal)
    {

        int l=nums.length;
        cal[0]=nums[0];
        cal[1]=Math.max(nums[0],nums[1]);

        for(int i=2;i<l;i++)
        {
            cal[i]=Math.max(cal[i-1],cal[i-2]+nums[i]);
        }

        return cal[l-1];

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

        int cal[]=new int[l];



        int val=value(nums,cal);
        
        return val;
    }
}
