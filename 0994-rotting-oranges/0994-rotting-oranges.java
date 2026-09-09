class Solution {
    public static int bfs(int grid[][] , int visited[][], int delRow[], int delCol[], Queue<Pair> q){
        int n = grid.length;
        int m = grid[0].length;
        int count = 0;
        while(!q.isEmpty()){
            int size = q.size();
            boolean rotten = false;
            for(int k = 0;k<size;k++){
                Pair p = q.poll();
                int row = p.row;
                int col = p.col;
                
                for(int i=0;i<4;i++){
                    int newRow = row + delRow[i];
                    int newCol = col + delCol[i];
                    if(newRow>=0 && newCol>=0 && newRow<n && newCol<m && visited[newRow][newCol]==0 && grid[newRow][newCol]==1) {
                        visited[newRow][newCol] = 1;
                        q.add(new Pair(newRow, newCol));
                        grid[newRow][newCol] = 2;
                        rotten = true;
                    }
                }
            
            }
            if(rotten){
                count++;
            }
            
        }
        return count;

    }
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int visited[][] = new int[n][m];
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        Queue<Pair> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                    q.add(new Pair(i,j));
                    visited[i][j] = 1;
                }
            }
        }
        int ans = bfs(grid,visited,delRow,delCol,q);
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    return -1;
                }
            } 
        }
        return ans;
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