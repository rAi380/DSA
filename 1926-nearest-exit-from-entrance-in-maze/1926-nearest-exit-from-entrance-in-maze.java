class Solution {
    public static int bfs(char maze[][],boolean visited[][],int delRow[],int delCol[],int r, int c){
        int n = maze.length;
        int m = maze[0].length;
        Queue<Pair> q = new LinkedList<>();
        visited[r][c] = true;
        q.add(new Pair(r,c));
        int count = 1;
        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0;k<size;k++){
                Pair node = q.poll();
                int row = node.row;
                int col = node.col;
                
                for(int i=0;i<4;i++){
                    int newRow = row + delRow[i];
                    int newCol = col + delCol[i];
                    if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && maze[newRow][newCol]!='+' && !visited[newRow][newCol]){
                        if((newRow==0 || newRow==n-1) || (newCol==0 || newCol==m-1)){
                            return count;
                        }
                        visited[newRow][newCol] = true;
                        q.add(new Pair(newRow,newCol));
                    }
                }
                
            }
            count++;
        }
        return -1;
    }
    public int nearestExit(char[][] maze, int[] entrance) {
        int n = maze.length;
        int m = maze[0].length;
        boolean visited[][] = new boolean[n][m];
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        return bfs(maze,visited,delRow,delCol,entrance[0],entrance[1]);
    }
}
class Pair{
    int row;
    int col;
    public Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}