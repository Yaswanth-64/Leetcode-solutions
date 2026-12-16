class Solution {
    public int[] sortArrayByParity(int[] a) {
        int n = a.length;
        int i =0,j=n-1;
        while(i<j)
        {
            if(a[i]%2 == 0) i++;
            else if(a[j]%2 != 0) j--;
            else{
                int tem = a[i];
                a[i] =a[j];
                a[j] = tem;
                i++;
                j--;
            }
        }return a;
    }
}