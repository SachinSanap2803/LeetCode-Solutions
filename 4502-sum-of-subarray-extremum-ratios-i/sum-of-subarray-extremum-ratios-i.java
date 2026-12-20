class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double sum = 0;

        for(int i=0; i<n; i++) {
            double mini = nums[i];
            double maxi = nums[i];

            for(int j=i; j<n; j++) {
                mini = Math.min(mini, nums[j]);
                maxi = Math.max(maxi, nums[j]);

                sum += (maxi / mini);
            }
        }

        return sum;
    }
} 