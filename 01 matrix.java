//lc 542 t.c ->O(n*m*4)+O(n*m) s.c ->O(n*m)
class Solution {
    public int[][] updateMatrix(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) {
            return new int[0][0];
        }
        int n = mat.length;
        int m = mat[0].length;
        int[][] vis = new int[n][m];
        int[][] dist = new int[n][m];
        Queue<pair> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j] == 0){
                    q.add(new pair(i,j,0));
                    vis[i][j] = 1;
                }
                // else{
                //     vis[i][j] = 0;
                // }
            }
        }
        int delrow[] = {-1,0,1,0};
        int delcol[] = {0,1,0,-1};
        while(!q.isEmpty()){
            pair curr = q.poll();
            int row = curr.first;
            int col = curr.second;
            int steps = curr.third;
            dist[row][col] = steps;
            for(int i=0;i<4;i++){
                int nrow = row+delrow[i];
                int ncol = col+delcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol] == 0){
                    vis[nrow][ncol] = 1;
                    q.add(new pair(nrow,ncol,steps+1));
                }
            }
        }
        return dist;
    }
}
class pair{
    int first;
    int second;
    int third;
    pair(int _first,int _second,int _third){
        this.first = _first;
        this.second = _second;
        this.third = _third;
    }
}
