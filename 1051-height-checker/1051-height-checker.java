class Solution {
    public int heightChecker(int[] nums) {
      int n= nums.length;
      int[] arr = new int[n];
      int[] exp = new int[n];
      for(int i=0; i<n; i++){
        arr[i] = nums[i];
      }
      Arrays.sort(nums);
      for(int i =0; i<n; i++){
        exp[i] = nums[i];
      }
      int c=0;  
      for(int i =0; i<n; i++){
        if(arr[i] != exp[i]){
            c++;
        }
      }
      return c;
    }
}