class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        int og = image[sr][sc];
        if(og==color){
            return image;
        }
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(sr,sc));
        image[sr][sc] = color;
        int delRow[] = {-1,0,1,0};
        int delCol[] = {0,1,0,-1};
        while(!q.isEmpty()){
            int size = q.size();
            for(int k=0;k<size;k++){
                Pair curr = q.poll();
                int row = curr.row;
                int col = curr.col;
                for(int i=0;i<4;i++){
                    int newRow = row + delRow[i];
                    int newCol = col + delCol[i];
                    if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && image[newRow][newCol]==og){
                        image[newRow][newCol] = color;
                        q.add(new Pair(newRow,newCol));
                    }
                }
            }

        }
        return image;

    }
}
class Pair{
    int row;
    int col;
    public Pair(int row,int col){
        this.row = row;
        this.col = col;
    }
}