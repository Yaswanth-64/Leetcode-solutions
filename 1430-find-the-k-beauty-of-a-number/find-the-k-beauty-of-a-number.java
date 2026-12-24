class Solution {
    public int divisorSubstrings(int num, int k) {
        int cnt=0;
        int n =0;
        int nu = num;
        while(nu >0)
        {
            n++;
            nu = nu/10;
        }
        for(int i =0;i<=n-k;i++)
        {
            String s = String.valueOf(num);
            String st = s.substring(i,i+k);
            int a = Integer.valueOf(st);
            if(a!=0 && num%a == 0 ) cnt++;
        }





        return cnt;
    }
}