class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        sort(nums);
        for(int i = 0; i<n; i++){
            if(nums[i] != i+1){
                return nums[i];
            }
        }
        return n;
    }
    static void sort(int[] arr){
        int l = arr.length;
        int i = 0;
        while(i<l){
            int current = arr[i]-1;
            if(arr[i] != arr[current]){
                swap (arr, i, current);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}