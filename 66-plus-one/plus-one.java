import java.math.BigInteger;
class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;


        String s = "";
        for(int i =0;i<n;i++)
        {
            String st = String.valueOf(digits[i]);
            s = s+st;
        }
        BigInteger nm = new BigInteger(s);
        nm = nm.add(BigInteger.ONE);
        String sm = String.valueOf(nm);
        int m = sm.length();
        int b[] = new int [m];
        for(int i =0;i<m;i++)
        {
            b[i]= Integer.valueOf(sm.charAt(i))-'0';
        }return b;
        
    
   }
}