//GFG t.c ->O(n*m*4)+O(log n) s.c ->O(n*m)
import java.util.*;

class Solution {
    public int distinctIslands(ArrayList<String> grid) {
        if (grid == null || grid.isEmpty() || grid.get(0).isEmpty()) {
            return 0;
        }

        int n = grid.size();
        int m = grid.get(0).length();
        int[][] vis = new int[n][m];
        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, 1, 0, -1};
        HashSet<ArrayList<String>> st = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (vis[i][j] == 0 && grid.get(i).charAt(j) == 'L') {
                    ArrayList<String> shape = new ArrayList<>();
                    dfs(i, j, vis, grid, shape, i, j, delrow, delcol);
                    st.add(shape);
                }
            }
        }

        return st.size();
    }

    private void dfs(int row, int col, int[][] vis, ArrayList<String> grid,
                     ArrayList<String> shape, int row0, int col0,
                     int[] delrow, int[] delcol) {
        vis[row][col] = 1;
        shape.add((row - row0) + " " + (col - col0));

        int n = grid.size();
        int m = grid.get(0).length();

        for (int i = 0; i < 4; i++) {
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];
            if (nrow >= 0 && nrow < n && ncol >= 0 && ncol < m
                    && vis[nrow][ncol] == 0 && grid.get(nrow).charAt(ncol) == 'L') {
                dfs(nrow, ncol, vis, grid, shape, row0, col0, delrow, delcol);
            }
        }
    }
}
