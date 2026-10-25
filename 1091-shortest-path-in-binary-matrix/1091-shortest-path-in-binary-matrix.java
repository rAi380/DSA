class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        Queue<Pair> q = new LinkedList<>();
        if(grid[0][0]==1 || grid[n-1][n-1]==1){
            return -1;
        }
        q.add(new Pair(1,0,0));
        grid[0][0] = 1;
        int delRow[] = {-1, -1, -1, 0, 0, 1, 1, 1};
        int delCol[] = {-1, 0, 1, -1, 1, -1, 0, 1};
        while(!q.isEmpty()){
            Pair curr = q.poll();
            int distance = curr.distance;
            int row = curr.row;
            int col = curr.col;
            if(row==n-1 && col==n-1){
                return distance;
            }
            for(int i=0;i<8;i++){
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                if(newRow>=0 && newRow<n && newCol>=0 && newCol<n && grid[newRow][newCol]==0){
                    grid[newRow][newCol] = 1;
                    q.add(new Pair(distance+1,newRow,newCol));
                }
            }
        }
        return -1;
    }
}
class Pair{
    int row;
    int col;
    int distance;
    public Pair(int distance,int row,int col){
        this.distance = distance;
        this.row = row;
        this.col = col;
    }
}