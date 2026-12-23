class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int a[] = new int [n];
        if(k== 0) return a;
        else if(k > 0)
        {
            int i=0;
            while(i<n)
            {
                int sum=0;
                int j =0;
                while(j<k)
                {
                    int id = (i+1+j)%n;
                    sum += code[id];
                    j++;
                }a[i] = sum;
                i++;
            }
        }else{
            k = -k;
            int i =0;
            while(i<n)
            {
                int sum =0;
                int j=0;
                while(j<k)
                {
                    int id = (i-1-j +n)%n;
                    sum += code[id];
                    j++;
                }a[i] = sum;
                i++;
            }
        }
        return a;
    }
}