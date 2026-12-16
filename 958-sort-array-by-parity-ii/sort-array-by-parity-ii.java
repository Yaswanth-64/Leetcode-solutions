class Solution {
    public int[] sortArrayByParityII(int[] a) {
        int n = a.length;
        int i =0,j=1;
        while(i<n && j<n)
        {
            if(a[i]%2 == 0) i= i+2;
            else if(a[j]%2 !=0)j= j+2;
            else{
                int tem = a[i];
                a[i] = a[j];
                a[j] = tem;
                i= i+2;
                j= j+2;
            }
        }return a;

    }
}