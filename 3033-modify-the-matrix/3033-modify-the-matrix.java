class Solution {
    public int[][] modifiedMatrix(int[][] matrix) {
    
       int n = matrix.length;
       int m  = matrix[0].length;
       
       for(int i =0; i<n; i++){
         for(int j =0; j<m; j++){
           if(matrix[i][j] == -1){
             int max =0;
             for(int k =0; k<n; k++){
                if(matrix[k][j]> max){
                    max = matrix[k][j];
                }
             }
              matrix[i][j] = max;
           }
         }
       }
        return matrix;
    }
}