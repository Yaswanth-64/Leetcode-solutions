class Solution {
    public boolean isval(int n,int []nums)
    {
        for(int i =0;i<nums.length;i++)
        {
            if(n<1) return false;
            n = n +nums[i];
        }if(n <1) return false;
        else return true;
    }
    public int minStartValue(int[] nums) {
        int n = nums.length;
        for(int i = 1 ;i<10000 ;i++)
        {
            if(isval(i,nums)) return  i;
        }return 101;
    }
}