class Solution {
    public int firstMatchingIndex(String s) {
        int n =s.length();
        int i =0;
        char a[] = s.toCharArray();
        while(i<=n/2)
        {
            if(a[i] == a[n-i-1]) return i;
            i++;
        }return -1;
    }
}