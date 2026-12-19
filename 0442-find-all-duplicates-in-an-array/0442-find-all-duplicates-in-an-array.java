class Solution {
    public List<Integer> findDuplicates(int[] nums) {
       int l = nums.length;
       ArrayList<Integer> list = new ArrayList<> ();
          sort(nums);
          for(int i =0; i<l; i++){
            if(nums[i] != i+1){
                list.add(nums[i]);
            }
          }
          return list;
    }
     static void sort(int[] arr){
       int n = arr.length;
       int i = 0;
       while(i<n){
        int c  = arr[i] -1;
        if(arr[i] != arr[c]){
            swap(arr,i, c);
        }
        else{
            i++;        }
       }
     }
     static void swap(int[]arr, int f, int sec){
        int temp = arr[f];
         arr[f] = arr[sec];
         arr[sec] = temp;
     }
}