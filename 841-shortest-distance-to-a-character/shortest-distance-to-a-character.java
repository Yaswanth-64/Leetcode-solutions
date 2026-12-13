class Solution {
    public int[] shortestToChar(String s, char c) {
        char a[] = s.toCharArray();
        int n = s.length();
        int l[] = new int [n];
        int r[]= new int [n];
        int c1=0;
        int c2=0;

        int prev = -n;
        for(int i =0;i<n;i++)
        {
            if(a[i] == c)
            {
                prev = i;
                l[i] = 0;
            }else{
                l[i] = i-prev;
            }
        }
        
        int pre = Integer.MIN_VALUE;
        for(int i = n-1 ; i>=0 ;i--)
        {
            if(a[i] == c)
            {
                pre = i;
                r[i] = 0;
            }else{
                r[i] = pre -i;
            }
        }
        int res[] = new int [n];
        for(int i =0;i<n;i++)
        {
            res[i] = Math.min(l[i],r[i]);
        }
        return res;
        
    }
}