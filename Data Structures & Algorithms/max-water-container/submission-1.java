class Solution {
    public int maxArea(int[] heights) {
        int l=0;
        int r=heights.length-1;
        int maxval=-1;
        while(l<=r)
        {
            int min=Math.min(heights[l],heights[r]);
            int val=(r-l)*Math.min(heights[l],heights[r]);
            maxval=Math.max(maxval,val);
            
            if(min==heights[r])
            {
                r--;
            }
            else
            {
                l++;
            }
         
        }
       return maxval;
    }
}
