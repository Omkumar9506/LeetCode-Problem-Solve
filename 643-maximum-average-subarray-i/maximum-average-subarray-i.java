class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double currSum = 0;
        for(int i=0; i<=k-1; i++){
            currSum = currSum + nums[i];
        }

        double maxSum = currSum;

        for(int i=k; i<nums.length; i++){
            currSum = currSum + nums[i] - nums[i-k];

            if(maxSum < currSum){
                maxSum = currSum;
            }
        }
        return maxSum/k;
    }
}