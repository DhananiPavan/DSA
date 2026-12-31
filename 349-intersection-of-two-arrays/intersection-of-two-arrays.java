class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
      Set<Integer> s= new HashSet<>();
      List<Integer> ls= new ArrayList<>();
      for(int x:nums1){
        s.add(x);
      }
      
      for(int x:nums2){
        if(s.contains(x)){
          ls.add(x);
          s.remove(x);  
        }
      }
      int ans1[]=new int[ls.size()];
      int i =0;
      for(int x:ls){
        ans1[i]=x;
        i++;
      }  
      return ans1;

    }
}