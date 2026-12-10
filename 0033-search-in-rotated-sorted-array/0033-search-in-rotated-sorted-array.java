class Solution {
    public int search(int[] arr, int target) {
        int peak = peakElement(arr);
        if(peak == -1){
            return BinarySearch(arr, target, 0, arr.length-1);
        }
        if(arr[peak] == target){
            return peak;
        }
        if(target>= arr[0]){
            return BinarySearch(arr, target, 0, peak-1);
        }
        return BinarySearch(arr, target, peak+1, arr.length-1);
        
    }
      static int peakElement(int[] arr){
        int n = arr.length;
        int start = 0; 
        int end = n-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            if(mid< end && arr[mid]> arr[mid+1]){
                return mid;   
            }
            if(mid> start&& arr[mid]< arr[mid-1]){
                return mid-1;
            }
            if(arr[mid]<= arr[start]){
                end = mid-1;
            }
            else{
                start = mid+1;
            }

        }
        
       return -1; 
       
      }
      static int BinarySearch(int[] arr, int target,int start, int end){
        while(start<= end){
            int mid = start+(end-start)/2;

            if(arr[mid] == target){
                return mid;
            }
            else if(arr[mid]> target){
                end = mid-1;
            }
            else{
                start = mid +1;
            }
        }
        return -1;
      }

}