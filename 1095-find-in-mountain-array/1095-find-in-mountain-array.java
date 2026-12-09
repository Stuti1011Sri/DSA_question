/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray MountainArray) {
       int peak = peakElemnet(MountainArray);
       int first = OrderAgnostic(MountainArray, target, 0, peak);
       int second = OrderAgnostic(MountainArray ,target, peak+1, MountainArray.length()-1);
       if(first != -1){
        return first;
       }
       else{
        return second;
       }
       
    }
       public int peakElemnet(MountainArray MountainArray){
        int l = MountainArray.length();
        int start =0;
        int end = l-1;
        while(start< end){
            int mid = start+( end- start)/2;
            if(MountainArray.get(mid)<MountainArray.get(mid+1)){
                start = mid+1;
            }
            else{
                end = mid;
            }
        }
        return start;
       }
       public int OrderAgnostic(MountainArray MountainArray, int target, int start, int end){
         int n = MountainArray.length();
         boolean isAsc = MountainArray.get(start)< MountainArray.get(end);
         while(start<=end){
            int mid = start+(end - start)/2;
            if(target== MountainArray.get(mid)){
                return mid;
            }
            if(isAsc){
                if(target < MountainArray.get(mid)){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            else{
                if(target< MountainArray.get(mid)){
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
         }
         return -1;
       }
    
}