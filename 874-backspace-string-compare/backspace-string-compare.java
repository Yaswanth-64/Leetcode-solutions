class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder sb1 = new StringBuilder(s);
        StringBuilder sb2 = new StringBuilder(t);

        while(sb1.indexOf("#") != -1)
        {
            int in = sb1.indexOf("#");
            sb1.deleteCharAt(in);
            if(in>0)sb1.deleteCharAt(in-1);
        }

        while(sb2.indexOf("#") != -1)
        {
            int in = sb2.indexOf("#");
            sb2.deleteCharAt(in);
            if(in>0)sb2.deleteCharAt(in-1);
        } 
        // System.out.println(sb1+" "+sb2);

        return sb1.toString().equals(sb2.toString());

    }
}