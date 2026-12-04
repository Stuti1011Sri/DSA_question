class Solution {
    public List<Integer> luckyNumbers(int[][] matrix) {
        
    
        ArrayList<Integer> list = new ArrayList<>();
        for(int i =0; i<matrix.length; i++){
            int min = matrix[i][0];
            int col=0;
            for(int j =0; j<matrix[i].length; j++){
    
                if(min> matrix[i][j]){
                    min = matrix[i][j];
                    col =j;
                }
            }
            int max = matrix[0][col];
            for(int k =0; k<matrix.length; k++){
            
                if(max <matrix[k][col]){
                    max = matrix[k][col];
                }
                
            }
            if(min == max){
                list.add(min);
;            }
            
        }
        return list;
    
    }
}