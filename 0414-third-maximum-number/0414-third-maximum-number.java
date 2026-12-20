class Solution {
    public int thirdMax(int[] nums) {
    //    Arrays.sort(nums);
    //    int l = nums.length;
    //    long first = Long.MIN_VALUE;
    //   long second = Long.MIN_VALUE;
    //    long thirdmax= Long.MIN_VALUE;
    //    long max = nums[l-1];
    //     boolean hasthirdmax = false;
       
    //    if(l>2){
    //         for(int i = 0; i<l; i++){
    //            if(nums[i]> first){
    //                first = nums[i];
    //             }
    //         }
    //         for(int i = 0; i<l; i++){
    //             if(nums[i] != first && nums[i]> second){
    //                 second = nums[i];
    //             }
    //         }
    //         for(int i = 0; i<l; i++){
    //             if(nums[i] != first && nums[i] != second && nums[i]>thirdmax){
    //                 thirdmax= nums[i];
    //                 hasthirdmax = true;
    //             }
    //         }
    //        if(hasthirdmax == true){
    //            return (int)thirdmax;
    //         }
    //    }
    //   return (int)max;
      int n = nums.length;
      Arrays.sort(nums);
      int max = nums[n-1];
      int c = 0;
      for(int i=n-2; i>=0; i--){
        if(nums[i]!= max){
           c++;
           max = nums[i];
        }
        if(c==2){
            return  max;
        }
      }
      
      return nums[n-1];

     }
}
