class Solution {
    public int thirdMax(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        // if(n<=2) return nums[n-1];
        int dis=1;
        int i = n-2;
        while(i>=0)
        {
            if(nums[i] != nums[i+1])
            {
                dis++;
                if(dis == 3)
                {
                    return nums[i];
                }
            }
            
            i--;
        }       
        if(dis < 3) return nums[n-1];
        return 0;

    }
}