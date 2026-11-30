class Solution {
    public int countConsistent(int[] nums) {
        int n = nums.length;
        int count = 0;

        for(int i=0; i<n; i++) {
            int min = nums[i]; 
            int bitwiseAnd = nums[i];

            for(int j=i; j<n; j++) {
                if(nums[j] < min) {
                    min = nums[j];
                }

                bitwiseAnd &= nums[j];

                if(bitwiseAnd == min) {
                    count++;
                }
            }
        }

        return count;
    }
} 