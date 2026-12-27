class Solution {
    public int minInsertions(String s) {
        int dp[][]= new int[s.length()+1][s.length()+1];
       for(int i=1;i<s.length()+1;i++){
        for(int j=1;j<s.length()+1;j++){
            if(s.charAt(j-1)==s.charAt(s.length()-(i))){
                dp[i][j]=1+dp[i-1][j-1];
            }
            else{
                dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
            }

        }
       }
       return s.length()-dp[s.length()][s.length()];
    }
}