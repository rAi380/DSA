class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        boolean visited[][] = new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(solve(board,word,i,j,0,visited)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean solve(char[][] board,String word,int row,int col,int idx,boolean visited[][]){
        int n = board.length;
        int m = board[0].length;
        if(row<0 || row>=n || col<0 || col>=m){
            return false;
        }
        if(visited[row][col]){
            return false;
        }
        
        if(board[row][col]!=word.charAt(idx)){
            return false;
        }
        if(idx==word.length()-1){
            return true;
        }
        visited[row][col] = true;
        boolean down = solve(board,word,row+1,col,idx+1,visited);
        boolean up = solve(board,word,row-1,col,idx+1,visited);
        boolean right = solve(board,word,row,col+1,idx+1,visited);
        boolean left = solve(board,word,row,col-1,idx+1,visited);
        visited[row][col] = false;
        return down || up || right || left;
    }
}