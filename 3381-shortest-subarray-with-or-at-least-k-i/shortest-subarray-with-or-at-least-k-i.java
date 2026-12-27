class Solution {
    public int minimumSubarrayLength(int[] nums, int k) {
        int n = nums.length;
        int min = n +1;
        for(int i = 0 ; i < n ;i++ )
        {
            int en =i;
            int or =0;
            while(en >=0)
            {
                or = or | nums[en];
                if(or >= k) 
                {
                    min = Math.min(min,i-en+1);
                    break;
                }en--;
            }
        }if(min  == n+1) return -1;
        else return min;
    }
}