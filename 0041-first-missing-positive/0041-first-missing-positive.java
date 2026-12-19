class Solution {
    public int firstMissingPositive(int[] nums) {
    //     int n = nums.length;
        
    //     boolean[] arr = new boolean[ n+1];
    //     for(int i=0; i<n; i++){
    //         if(nums[i]>0 && nums[i]<=n){
    //             arr[nums[i]] = true;
    //         }
    //     }
    //         for( int i=1; i< n+1; i++){
    //             if(arr[i] == false){
    //                 return i;
    //             }
    //         }
        
    //     return n+1;
    //
    int n = nums.length;
    sort(nums); 
    for(int i=0; i<n; i++){
        if(nums[i] != i+1){
            return i+1;
        }
    }
     return n+1;
    }
    static void sort(int[] arr){
        int n = arr.length;
        int i =0;
        while(i<n){
            int c = arr[i]-1;
            if(arr[i]>0&& arr[i]<=n && arr[i] != arr[c]){
                swap(arr, i, c);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int[] arr,int first,int sec){
        int temp = arr[first];
        arr[first] = arr[sec];
        arr[sec] = temp;
    }
}