//lc 130 t.c ->O(n*m*4) +O(n) = O(n*m) s.c ->O(n*m)
class Solution {
    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }
        int n = board.length;
        int m = board[0].length;
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        int[][] vis = new int[n][m];
        for(int j=0;j<m;j++){
            if(vis[0][j] == 0 && board[0][j] == 'O'){
                dfs(0,j,vis,board,delrow,delcol);
            }
            if(vis[n-1][j] == 0 && board[n-1][j] == 'O'){
                dfs(n-1,j,vis,board,delrow,delcol);
            }

        }
        for(int i=0;i<n;i++){
            if(vis[i][0] == 0 && board[i][0] == 'O'){
                dfs(i,0,vis,board,delrow,delcol);
            }
            if(vis[i][m-1] == 0 && board[i][m-1] == 'O'){
                dfs(i,m-1,vis,board,delrow,delcol);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j] == 0 && board[i][j] == 'O'){
                    board[i][j] = 'X';
                }
            }
        }
        //System.out.print(board);
    }
    private static void dfs(int row,int col,int[][] vis,char[][] mat,int[] delrow,int[] delcol){
        vis[row][col] = 1;
        int n = mat.length;
        int m = mat[0].length;
        for(int i=0;i<4;i++){
            int nrow = row+delrow[i];
            int ncol = col+delcol[i];
            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && mat[nrow][ncol] == 'O' && vis[nrow][ncol] == 0){
                dfs(nrow,ncol,vis,mat,delrow,delcol);
            }
        }
    }
}
