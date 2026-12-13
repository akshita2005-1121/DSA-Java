class Solution {
    public void setZeroes(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
     int[]row=new int[n];
     int[]col=new int[m];
     int i,j;
     for(i=0;i<n;i++){
        for(j=0;j<m;j++){
            if(matrix[i][j]==0){
                row[i]=1;
                col[j]=1;
            }
        }
     }
     for(i=0;i<n;i++){
        if(row[i]==1){
            markRow(matrix,i);
        }
     }
     for(j=0;j<m;j++){
        if(col[j]==1){
            markCol(matrix,j);
        }
     }
    }
    public void markRow(int[][]mat,int i){
        int j;
        for(j=0;j<mat[0].length;j++){
            mat[i][j]=0;
        }
    }
        public void markCol(int[][]mat,int j){
        int i;
        for(i=0;i<mat.length;i++){
            mat[i][j]=0;
        }
    }
}