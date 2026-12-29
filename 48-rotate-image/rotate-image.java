class Solution {
    public void rotate(int[][] mat) {
        int n= mat.length;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                int x = mat[i][j];
                mat[i][j]=mat[j][i];
                mat[j][i]=x;
            }
        }
        for(int i=0;i<n;i++)
        {
            int start=0;
            int end=n-1;
            while(start<end)
            {
                int x =mat[i][start];
                mat[i][start]=mat[i][end];
                mat[i][end]=x;
                start++;
                end--;
            }
        }
       

                                                                        

    }
}