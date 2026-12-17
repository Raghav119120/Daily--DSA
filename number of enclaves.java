//GFG t.c ->O(n*m*4) = O(n*m)and s.c ->O(n*m)
class Solution {
    public int cntOnes(int[][] grid) {
        // code here
        int n = grid.length;
        int m = grid[0].length;
        Queue<pair> q = new LinkedList<>();
        int[][] vis = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i == 0 || j == 0 || i==n-1||j==m-1){
                    if(grid[i][j] == 1){
                        q.add(new pair(i,j));
                        vis[i][j] = 1;
                    }
                }
            }
        }
        int delrow[] = {-1,0,1,0};
        int delcol[] = {0,1,0,-1};
        while(!q.isEmpty()){
            pair curr = q.poll();
            int row = curr.first;
            int col = curr.second;
            for(int i=0;i<4;i++){
                int nrow = row+delrow[i];
                int ncol = col+delcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol] == 0 && grid[nrow][ncol] == 1){
                    q.add(new pair(nrow,ncol));
                    vis[nrow][ncol] = 1;
                }
            }
        }
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 1 && vis[i][j] == 0){
                    count++;
                }
            }
        }
        return count;
    }
}

class pair{
    int first;
    int second;
    pair(int first,int second){
        this.first = first;
        this.second = second;
    }
}
