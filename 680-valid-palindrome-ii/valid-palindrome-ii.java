class Solution {
    public boolean ispal(char a[] ,int left,int right)
    {
        while(left<right)
        {
            if(a[left] != a[right]) return false;
            else{
                left++;
                right--;
            }
        }return true;
    }
    public boolean validPalindrome(String s) {
        int n =s.length();
        boolean r1 = false,r2=false;
        char a[] = s.toCharArray();
        int left =0,right = n-1;
        int f=0;
        while(left<right)
        {
            if(a[left] == a[right])
            {
                left++;
                right--;
            }else{
                
                 return ispal(a,left,right-1)|| ispal(a,left+1,right);
            }
        } return true;
    }
}