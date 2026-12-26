class Solution {
    public int countGoodSubstrings(String s) {
        int n = s.length();
        char a[] = s.toCharArray();
        int cnt=1;
        for(int i =0;i<=n-3;i++)
        {
            if(a[i] != a[i+1] && a[i+1] != a[i+2] && a[i] != a[i+2]) cnt++;
        }return cnt-1;
    }
}