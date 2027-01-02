class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int ans=-1;
      for(char c:s.toCharArray()){
        if(Character.isDigit(c)){
            if(max<(c-'0')){
                ans=max;
                max=c-'0';
                
                
            }
            else if(c-'0'<max && c-'0'> ans){
                ans=c-'0';
            }

        }
      }  
      return ans;
    }
}