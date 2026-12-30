class Solution {
    public int maximumCount(int[] nums) {
     int n=0;
     int p=0;
     for(int x:nums){
        if(x>0)p++;
        if(x<0)n++;
     }   
     return Math.max(p,n);
    }
}