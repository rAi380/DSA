class Solution {
    public static void solve(int row, int N,char[][] board,List<List<String>> ans){
        if(row==N){
            ans.add(construct(board));
            return;
        }
        for(int i=0;i<N;i++){
            if(check(row,i,board)){
                board[row][i]='Q';
                solve(row+1,N,board,ans);
                board[row][i]='.';
            }
        }
    }

    public static boolean check(int r, int c, char[][] board){
        for(int i=r-1;i>=0;i--){
            if(board[i][c]=='Q'){
                return false;
            }
        }

        for(int i=r-1 , j=c-1;i>=0 && j>=0;i-- , j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        for(int i=r-1 , j=c+1 ; i>=0 && j<board.length;i-- , j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        solve(0,n,board,ans);
        return ans;
    }
    public static List<String> construct(char[][] board){
        List<String> arr = new ArrayList<>();
        for(char[] row : board){
            arr.add(new String(row));
        }
        return arr;
    }
}