class Solution {
    public static void bfs(char board[][], int visited[][], Queue<Pair> q,int delRow[],int delCol[]){
        int n = board.length;
        int m = board[0].length;
        while(!q.isEmpty()){
            Pair p = q.poll();
            int row = p.row;
            int col = p.col;
            for(int i=0;i<4;i++){
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && visited[newRow][newCol]==0 && board[newRow][newCol]=='O'){
                    visited[newRow][newCol]=1;
                    board[newRow][newCol]='#';
                    q.add(new Pair(newRow,newCol));
                }
            }
        }
        
    }
    public void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        int visited[][] = new int[n][m];
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<m;i++){
            if(board[0][i]=='O' && visited[0][i]==0){
                visited[0][i]=1;
                board[0][i]='#';
                q.add(new Pair(0,i));
                
            }
            if(board[n-1][i]=='O' && visited[n-1][i]==0){
                visited[n-1][i]=1;
                board[n-1][i]='#';
                q.add(new Pair(n-1,i));
            }
        }
        for(int i=0;i<n;i++){
            if(board[i][0]=='O' && visited[i][0]==0){
                visited[i][0]=1;
                board[i][0]='#';
                q.add(new Pair(i,0));
            }
            if(board[i][m-1]=='O' && visited[i][m-1]==0){
                visited[i][m-1] = 1;
                board[i][m-1]='#';
                q.add(new Pair(i,m-1));
            }
        }

        bfs(board,visited,q,delRow,delCol);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='O'){
                    board[i][j]='X';
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(board[i][j]=='#'){
                    board[i][j]='O';
                }
            }
        }
        
        

    }
}
class Pair{
    int row;
    int col;
    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}