class Solution {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        if(mat.length * mat[0].length != r * c){
            return mat;
        }

        int[][] arr = new int[r][c];

        int x = 0;
        int y = 0;

        for(int i = 0; i < mat.length; i++){
            for(int j = 0; j < mat[0].length; j++){
                if(x == c){
                    x = 0;
                    y++;
                }
                arr[y][x] = mat[i][j];
                x++;
            }
        } 

        return arr;
    }
}