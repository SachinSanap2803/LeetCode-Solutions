// class Solution {
//     public long extremumRatioSum(int[] nums) {
//         int n = nums.length;
//         long sum = 0;

//         for(int i=0; i<n; i++) {
//             long mini = nums[i];
//             long maxi = nums[i];

//             for(int j=i; j<n; j++) {
//                 mini = Math.min(mini, nums[j]);
//                 maxi = Math.max(maxi, nums[j]);

//                 sum += (mini / maxi);
//             }
//         }

//         return sum;
//     }
// } 



class Solution {
    public long extremumRatioSum(int[] nums) {
        long count = 1;
        long ans = 0;

        for(int i=1; i<nums.length; i++) {
            if(nums[i] == nums[i-1]) {
                count++;
            } else {
                ans += (count * (count+1)) / 2;
                count = 1;
            }
        }

        ans += (count * (count+1)) / 2;

        return ans;
    }
} 