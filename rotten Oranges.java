//GFG t.c ->O(R*C) and s.c ->O(R*C)
class Solution {
    public int orangesRot(int[][] mat) {
        // code here
        int n = mat.length;
        int m = mat[0].length;
        Queue<pair> q = new LinkedList<>();
        int[][] vis = new int[n][m];
        int countFresh = 0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j] == 2){
                    q.add(new pair(i,j,0));
                    vis[i][j] = 2;
                }
                else{
                    vis[i][j] = 0;
                }
                if(mat[i][j] == 1){
                    countFresh++;
                }
            }
        }
        int time = 0;
        int delrow[] = {-1,0,1,0};
        int delcol[] = {0,1,0,-1};
        int count = 0;
        while(!q.isEmpty()){
            int r = q.peek().row;
            int c = q.peek().col;
            int t = q.peek().time;
            time=Math.max(time,t);
            q.remove();
            for(int i=0;i<4;i++){
                int nrow = r+delrow[i];
                int ncol = c+delcol[i];
                if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && vis[nrow][ncol] == 0 && mat[nrow][ncol] == 1){
                    q.add(new pair(nrow,ncol,t+1));
                    vis[nrow][ncol] = 2;
                    count++;
                }
            }
        }
        if(count!=countFresh) return -1;
        return time;
        
    }
}
class pair{
    int row;
    int col;
    int time;
    pair(int _row,int _col,int _time){
        this.row = _row;
        this.col = _col;
        this.time = _time;
    }
}


//user input
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Solution {
    public int orangesRot(int[][] mat) {
        if (mat == null || mat.length == 0 || mat[0].length == 0) {
            return 0;
        }

        int n = mat.length;
        int m = mat[0].length;
        Queue<Pair> q = new LinkedList<>();
        int[][] vis = new int[n][m];
        int countFresh = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 2) {
                    q.add(new Pair(i, j, 0));
                    vis[i][j] = 2;
                } else {
                    vis[i][j] = 0;
                }
                if (mat[i][j] == 1) {
                    countFresh++;
                }
            }
        }

        int time = 0;
        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, 1, 0, -1};
        int count = 0;

        while (!q.isEmpty()) {
            Pair curr = q.remove();
            int r = curr.row;
            int c = curr.col;
            int t = curr.time;
            time = Math.max(time, t);

            for (int i = 0; i < 4; i++) {
                int nrow = r + delrow[i];
                int ncol = c + delcol[i];
                if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m
                        && vis[nrow][ncol] == 0 && mat[nrow][ncol] == 1) {
                    q.add(new Pair(nrow, ncol, t + 1));
                    vis[nrow][ncol] = 2;
                    count++;
                }
            }
        }

        if (count != countFresh) {
            return -1;
        }
        return time;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows (n): ");
        int n = sc.nextInt();

        System.out.print("Enter number of columns (m): ");
        int m = sc.nextInt();

        int[][] mat = new int[n][m];
        System.out.println("Enter the matrix elements (0 = empty, 1 = fresh, 2 = rotten):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        Solution sol = new Solution();
        int result = sol.orangesRot(mat);
        System.out.println("Minimum time to rot all oranges: " + result);

        sc.close();
    }
}

class Pair {
    int row;
    int col;
    int time;

    Pair(int _row, int _col, int _time) {
        this.row = _row;
        this.col = _col;
        this.time = _time;
    }
}
