class Solution {
    public void rotate(int[][] matrix) {
      int n=matrix.length;
      int i;
      int j;
      for(i=0;i<n-1;i++){
        for(j=i+1;j<n;j++){
            
                Swapping(matrix, i,j);
            
        }
      }


        
          for(i=0;i<n;i++){
            int left=0;
            int right=matrix[i].length-1;
            while(left<right){
            int temp=matrix[i][left];
            matrix[i][left]=matrix[i][right];
            matrix[i][right]=temp;
            left++;
            right--;
            }
        }
        
    

    }
    public void Swapping(int[][]ma , int i,int j){
        int temp=ma[i][j];
        ma[i][j]=ma[j][i];
        ma[j][i]=temp;
    }
    
}