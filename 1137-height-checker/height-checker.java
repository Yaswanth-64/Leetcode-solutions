class Solution {
    public int heightChecker(int[] h) {
        int n = h.length;
        int a[] = new int [n];

        for(int i =0;i<n;i++)
        {
            a[i] = h[i];
        }

        int cnt=0;
        Arrays.sort(a);
        for(int i =0;i<n;i++)
        {
            if(a[i] != h[i]) cnt++;
        }

        return cnt;

    }
}