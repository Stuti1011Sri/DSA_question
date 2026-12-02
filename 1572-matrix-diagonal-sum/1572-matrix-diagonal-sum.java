class Solution {
    public int diagonalSum(int[][] mat) {
        int sum =0;
        int p_sum =0;
        int s_sum = 0;
        for(int i =0; i< mat.length; i++){
            for(int j = 0; j<mat[i].length; j++){
                if( i== j){
                    p_sum = p_sum  + mat[i][j];
                }
                if(i+j == mat.length-1 && i!=j){
                    s_sum = s_sum +mat[i][j];
                }

            }
        }
        sum = p_sum+ s_sum;
        return sum;
    }
}