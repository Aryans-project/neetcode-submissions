class Solution {
    public boolean bs(int[][] matrix,int i,int target)
    {
       int r=0;
       int l=matrix[0].length-1;

       while(r<=l)
       {

        int mid=r+(l-r)/2;

        int val=matrix[i][mid];
        
        if(val<target)
        {
            r=mid+1;
        }
        else if( val>target)
        {
            l=mid-1;
        }
        else if( val==target)
        {
           return true;
        }
       }

       return false;

    }
    public boolean searchMatrix(int[][] matrix, int target) {
       boolean ans=false;
       
       if( matrix.length==1)
       {
          return bs(matrix,0,target);
       }
       for(int i=-1;i<matrix.length-1;i++)
       {

          int val=matrix[i+1][0];
          if(val>=target || i==matrix.length-1)
          {
            if(val==target)
            {
                return true;
            }

            return bs(matrix,i,target);
          }

       }

       return ans;
    }
}
