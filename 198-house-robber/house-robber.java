class Solution {
    public int rob(int[] nums) {

        if (nums.length == 1) {
            return nums[0];
        }
        int prev1 = nums[0];
        int prev2 = nums[1];
        if (nums.length == 2) {
            return Math.max(prev1, prev2);
        }
        if(prev1>prev2){
            prev2=prev1;
        }
        for(int i=2;i<nums.length;i++){
            int temp=Math.max(prev2,prev1+nums[i]);
            prev1=prev2;
            prev2=temp;
        }


        return prev2;

    }
}