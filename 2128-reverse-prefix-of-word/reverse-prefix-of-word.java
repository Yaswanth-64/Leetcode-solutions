class Solution {
    public String reversePrefix(String word, char ch) {
        int n = word.length();
        StringBuilder sb1 = new StringBuilder(word.substring(0,word.indexOf(ch)+1));
        StringBuilder sb2 = new StringBuilder(word.substring(word.indexOf(ch)+1));
        return sb1.reverse().append(sb2).toString();
        
    }
}