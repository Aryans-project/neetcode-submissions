class Solution {

    public int value(int[] nums,int[] cal)
    {
        cal[0]=nums[0];
        cal[1]=nums[1];

        for(int i=2;i<nums.length;i++)
        {
            cal[i]=Math.max(nums[i-1],nums[i-2]+nums[i]);
        }

        return cal[nums.length-1];

    }
    public int rob(int[] nums) 
    {

        int cal[]=new int[nums.length];

        int val=value(nums,cal);
        
        return cal;
    }
}
