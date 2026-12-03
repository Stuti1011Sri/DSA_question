class Solution {
    public int maximumPopulation(int[][] logs) {
      int count =0;
      int max = 0;
      int year = 1950; //costraint me diya hai
      int[] arr = new int [101];
      for(int i =0; i<logs.length; i++){
        int birth = logs[i][0];
        int death = logs[i][1];
        arr[birth-1950]++;
        arr[death-1950]--;
      }
      for(int i =0; i<101; i++)  {
        count += arr[i];
        if(count > max){
            max = count;
            year = 1950+i;
        }

      }
      return year;
    }
}