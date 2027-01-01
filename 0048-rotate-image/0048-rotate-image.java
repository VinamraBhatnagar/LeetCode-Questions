class Solution {
    public void reverse(int[][]matrix,int row,int l,int r){
        while(l<r){
            int temp=matrix[row][l];
            matrix[row][l]=matrix[row][r];
            matrix[row][r]=temp;
            l++;
            r--;
        }
    }
    public void rotate(int[][] matrix) {
        int n=matrix.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i = 0; i < n; i++) {
            reverse(matrix, i, 0, n-1);
        }
    }
}