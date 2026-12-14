class Solution {
    public int jump(int[] nums) {
        int max=nums[0];
        int end=max;
        int jump=1;
        if(nums.length==1){
            return 0;
        }
        for(int i=1; i<nums.length-1; i++){
            if(i+nums[i]>max){
                max=i+nums[i];
            }
            if(i==end){
                end=max;
                jump++;
            }
        }
        return jump;
    }
}