class Solution {
    public String reverseOnlyLetters(String s) {
        StringBuilder sb = new StringBuilder(s);
        int n = s.length();
        int i=0,j=n-1;
        char a[] = s.toCharArray();
        while(i<j)
        {
            if(!Character.isLetter(a[i])) i++;
            else if(!Character.isLetter(a[j])) j--;
            else{
                char temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                i++;
                j--;
            }
        }return new String(a);
    }
}