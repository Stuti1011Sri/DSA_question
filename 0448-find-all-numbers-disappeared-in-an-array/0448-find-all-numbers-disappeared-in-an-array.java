class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int l = nums.length;
        ArrayList<Integer> list = new ArrayList<>();
         sort(nums);
        for(int i = 0; i<l; i++){
            if(nums[i] !=i+1){
                list.add(i+1);
            }
        }
        return list;
    }
    static void sort(int[] arr){
        int n = arr.length;
        int i = 0;
        while(i<n){
            int current = arr[i]-1;
            if( arr[i]!=arr[current]){
                swap(arr, i, current);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int[] arr, int first, int second){
        int temp= arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}