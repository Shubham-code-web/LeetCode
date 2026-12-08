class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        long currSum = 0;
        int ans = 0;
        long minAvgDiff = Integer.MAX_VALUE;
        
        for(int i = 0; i < n; i++){
            totalSum += nums[i];
        }

        for(int i = 0; i < n; i++){
            currSum += nums[i];

            long avg1 = currSum / (i + 1);
            long avg2 = (n - i - 1) == 0 ? 0 : (totalSum - currSum) / (n - i - 1);
            long diff = Math.abs(avg1 - avg2); 

            if(diff == 0){
                return i;
            }

            else if(diff < minAvgDiff){
                minAvgDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}