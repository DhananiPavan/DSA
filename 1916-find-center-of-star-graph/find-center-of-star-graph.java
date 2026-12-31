class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int[] x:edges){
           map.put(x[0],map.getOrDefault(x[0],0)+1);
           map.put(x[1],map.getOrDefault(x[1],0)+1);

        }
        int max=0;
        int ans=0;
        for(int[] x:edges){
            if(map.get(x[0])>max){
                ans=x[0];
                max=map.get(x[0]);
            }
            if(map.get(x[1])>max){
                ans=x[1];
                max=map.get(x[1]);
            }
        }
        return ans;
    }
}