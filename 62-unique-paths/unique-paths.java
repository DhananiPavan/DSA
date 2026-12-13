class Solution {
    public int uniquePaths(int m, int n) {
     //using 1d array
     int dp[]=new int[m*n];
     for(int i =0;i<m*n;i++){
        if(i<n || (i%n==0)){
            dp[i]=1;
        }
        else{
            dp[i]=dp[i-1]+dp[i-n];
        }
     }   
     return dp[(m*n)-1];
    }
}