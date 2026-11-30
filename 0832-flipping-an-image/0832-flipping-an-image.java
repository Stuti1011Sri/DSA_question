class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
       int n = image.length;
       int one = 1;
       int zero = 0;
       for(int i =0; i<n; i++){
        int left = 0;
        int right = image[i].length-1;
        while(left<=right){
            int temp = image[i][right];
            image[i][right] = image[i][left];
            image[i][left] = temp;
            if(image[i][right] == zero){
                image[i][right] = one;
            }
            else{
                image[i][right] =zero;
            }
            if(left != right){
                if(image[i][left] == one){
                    image[i][left] =zero;
                }
                else{
                    image[i][left] = one;
                }

            }
            left++;
            right--;
        }
       }
        return image;
    }
}