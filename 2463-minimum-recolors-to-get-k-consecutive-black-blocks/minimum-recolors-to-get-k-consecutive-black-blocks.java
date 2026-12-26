class Solution {
    public int minimumRecolors(String s, int k) {
        int n = s.length();
        char a[] = s.toCharArray();
        int cnt=0;
        for(int i =0;i<k;i++)
        {
            if(a[i] == 'W') cnt++;
        }int min = cnt;
        for(int i =k;i<n;i++)
        {
            if(a[i] == 'W') cnt++;
            if(a[i-k] == 'W') cnt--;

            min = Math.min(min,cnt);
        }return min;

    }
}