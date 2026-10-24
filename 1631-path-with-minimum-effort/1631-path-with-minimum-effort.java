class Solution {
    public int minimumEffortPath(int[][] heights) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y)-> x.distance - y.distance);
        int n = heights.length;
        int m = heights[0].length;
        int dist[][] = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dist[i][j] = Integer.MAX_VALUE;
            }
        }
        dist[0][0] = 0;
        pq.add(new Pair(0,0,0));
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        while(!pq.isEmpty()){
            Pair curr = pq.poll();
            int diff = curr.distance;
            int row = curr.row;
            int col = curr.col;
            if(row==n-1 && col==m-1){
                return diff;
            }
            for(int i=0;i<4;i++){
                int newRow = row + delRow[i];
                int newCol = col + delCol[i];
                if(newRow>=0 && newCol>=0 && newRow<n && newCol<m){
                    int newEffort = Math.max(Math.abs(heights[row][col] - heights[newRow][newCol]),diff);
                    if(newEffort < dist[newRow][newCol]){
                        dist[newRow][newCol] = newEffort;
                        pq.add(new Pair(newRow,newCol,newEffort));
                    }
                }
            }
        }
        return 0;
    }
}
class Pair{
    int row;
    int col;
    int distance;
    public Pair(int row,int col,int distance){
        this.row = row;
        this.col = col;
        this.distance = distance;
    }
}