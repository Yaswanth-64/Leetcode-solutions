class Solution {
    public String sol(int c)
    {
        StringBuilder sb = new StringBuilder();
        while(c-- >0)
        {
            int rem = c%26;
            char ch = (char)('A' + rem);
            sb.append(ch);
            c = c/26;

        }return sb.reverse().toString();
    }
    public String convertToTitle(int c) {
        return sol(c);

    }
}