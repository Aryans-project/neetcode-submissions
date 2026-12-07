class Solution {
    public int missingNumber(int[] nums) {
        
        int l=nums.length-1;
        Arrays.sort(nums);
        for(int i=0;i<l;i++)
        {
            if(nums[i+1]-nums[i]!=1)
            {
                return nums[i]+1;
            }
            
        }

        if(nums[0]!=0)
        {
            return 0;
        }
       
       return nums[l]+1;
    }
}
