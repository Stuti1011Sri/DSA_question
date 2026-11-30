class Solution {
    public int[] createTargetArray(int[] nums, int[] index) {
       int  n = nums.length;
      int  m = index.length;
      List<Integer> ans = new ArrayList<>();
      int[] target  = new int [n];  
      for(int i = 0 ; i<m; i++){
        ans.add(index[i], nums[i]);

      }
      for(int i =0 ; i<n; i++){
        target[i]= ans.get(i);
      }
      
      return target;
    }
}