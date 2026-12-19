class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        sort(nums);
        for(int i =0; i<n; i++){
            if(nums[i] !=i+1){
                return new int[]{nums[i], i+1};
            }
        }
        return new int[]{-1};
    }
    static void sort(int[] arr){
        int l = arr.length;
        int i = 0;
        while(i<l){
            int c = arr[i] -1;
            if(arr[i]!= arr[c]){
                swap(arr, i, c);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int[]arr, int first, int sec){
        int temp = arr[first];
        arr[first] = arr[sec];
        arr[sec] = temp;
    }
}