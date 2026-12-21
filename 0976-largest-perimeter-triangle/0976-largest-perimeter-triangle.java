class Solution {
    public int largestPerimeter(int[] nums) {
       int n = nums.length;
       int s=0;
    
       Arrays.sort(nums);
      for(int i =n-1; i>=2; i--){ 
       if(nums[i-1]+nums[i-2]> nums[i]){
          s = nums[i-1]+ nums[i-2]+ nums[i];
          return s;
       }
      }
       return 0;
       
    }
}