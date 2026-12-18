class Solution {
    public int missingNumber(int[] nums) {
    //   int l = nums.length;
    //   int sum = 0;
    //   for(int i = 0; i< l; i++){
    //     sum += nums[i];
    //   }  
    //   int missing= l*(l+1)/2;
    //     for(int i = 0; i<l; i++){
    //       if(sum != missing){
    //           return (missing-sum);
    //       }
    //     }
    //   return 0;
    sort(nums);
    int l = nums.length;
     for(int i=0; i<l; i++){
      if(nums[i]!=i){
        return i;

      }
     }
     return l;
    }
     static void sort(int arr[]){
      int n = arr.length;
      int i =0;
      while(i<n){
        int correct = arr[i];
        if(arr[i]<n && arr[i] != arr[correct]){
           swap(arr, i, correct);
        }
        else{
            i++;
        }
      }
        
    }
     static void swap(int[]arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] =  temp;
    }
} 