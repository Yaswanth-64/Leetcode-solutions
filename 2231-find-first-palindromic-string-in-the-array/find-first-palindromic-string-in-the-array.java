class Solution {
    public static boolean pali(String s)
    {
        int i =0;
        int j = s.length()-1;
        while(i<j)
        {
            if(s.charAt(i) != s.charAt(j)) return false;
            i++;
            j--;
        }return true;
    }
    public String firstPalindrome(String[] words) {
        int n = words.length;
        
        for(int i =0;i<n;i++)
        {
            if(pali(words[i]))
            {
                return words[i]; 
            }
        }return "";
    }
}