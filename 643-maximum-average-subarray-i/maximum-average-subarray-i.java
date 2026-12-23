class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int  n = nums.length;
        
        double sum=0;
            for(int j =0 ; j<k ; j++)
            {
                sum+= nums[j];
            }
            double avg =sum/k;
        
        for(int i =k;i<n;i++)
        {
            sum = sum - nums[i-k] + nums[i] ;
            avg = Math.max(avg,sum/k);
        }return avg;

    }
}