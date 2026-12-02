class Solution {
    public int findNumbers(int[] nums) {
     int l = nums.length;
     int even = 0;
     
     for(int i=0; i<l; i++){
        int num = nums[i];
        int c=0;
        while(num>0){
           int d = num%10;
            c++;
            num = num/10;
        }
           if(c%2 ==0){
            even++;
           } 
        
     }
     return even;   
    }
}