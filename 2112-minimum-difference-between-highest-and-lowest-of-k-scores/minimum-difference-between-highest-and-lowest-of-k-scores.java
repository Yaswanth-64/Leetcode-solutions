class Solution {
    public int minimumDifference(int[] nums, int k) {
        int n = nums.length;
        if(k == 1) return 0;

        Arrays.sort(nums);
        int md = Integer.MAX_VALUE;
        for(int i =0;i<= n-k;i++)
        {
            int d = nums[i+k-1] - nums[i];
            md = Math.min(md,d);
        }return md;
    }
}