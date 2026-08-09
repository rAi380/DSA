class Solution {
    public void setZeroes(int[][] matrix) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==0){
                    arr.add(i);
                    arr.add(j);
                }
            }
        }
        for(int k = 0; k < arr.size(); k += 2){
            int row = arr.get(k);
            int col = arr.get(k+1);

            for(int j = 0; j < matrix[0].length; j++){
                matrix[row][j] = 0;
            }

            for(int i = 0; i < matrix.length; i++){
                matrix[i][col] = 0;
            }
        }
    }
}