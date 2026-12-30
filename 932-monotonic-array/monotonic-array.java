class Solution {
    public boolean isMonotonic(int[] nums) {
        int n = nums.length;

        if(n == 1 || n == 2) return true;

        boolean asc = true;

        if(nums[0] > nums[n-1]) {
            asc = false;
        }

        for(int i = 0; i < n-1; i++) {
            if(!asc && nums[i] < nums[i+1]) {
                return false;
            } 
            else if(asc && nums[i] > nums[i+1]) {
                return false;
            }
        }

        return true;
    }
}