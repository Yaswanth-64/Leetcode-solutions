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
                f=1;
                 r1 = ispal(a,left,right-1);
                 r2 = ispal(a,left+1,right);
                 
                 if(r1) {
                    left++;
                    right = right-2;
                 }else{
                    left = left+2;
                    right--;
                 }
                 if(!r1 && !r2) return false;
            }
        }if(r1 || r2 || f==0) return true;
        else return false;
    }
}