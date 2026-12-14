class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int n=A.length;
        int c[]=new int[n];
        int[] inc=new int[n+1];
        int count=0;
        for(int i=0;i<n;i++)
        {
            inc[A[i]]++;
            if(inc[A[i]]==2)
            count++;
            inc[B[i]]++;
            if(inc[B[i]]==2)
            count++;
            c[i]=count;
        }
        return c;
    }
}