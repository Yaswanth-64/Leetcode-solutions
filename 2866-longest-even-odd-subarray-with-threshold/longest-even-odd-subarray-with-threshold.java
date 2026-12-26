class Solution {
    public int longestAlternatingSubarray(int[] nums, int t) {
        int n  = nums.length;
        int l =0;
        int max = 0;
        while(l < n)
        {
            if(nums[l]%2 == 0 && nums[l] <= t)
            {
                int r = l+1;
                while(r<n && nums[r]<=t && nums[r]%2 != nums[r-1]%2)
                {
                    r++;
                }
                max = Math.max(max,r-l);
                l=r;
            }else l++;
        }return max;

    }
}