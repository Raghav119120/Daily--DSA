//GFG t.c ans s.c ->O(n*m)
class Solution {
    public int shortestPath(int[][] mat, int[] src, int[] dest) {
        int n = mat.length;
        int m = mat[0].length;

        int sr = src[0], sc = src[1];
        int drDest = dest[0], dcDest = dest[1];

        if (sr < 0 || sr >= n || sc < 0 || sc >= m ||
            drDest < 0 || drDest >= n || dcDest < 0 || dcDest >= m) {
            return -1;
        }
        if (mat[sr][sc] != 1 || mat[drDest][dcDest] != 1) {
            return -1;
        }
        if (sr == drDest && sc == dcDest) {
            return 0;
        }

        Queue<tuple> q = new LinkedList<>();
        int[][] dist = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                dist[i][j] = (int) 1e9;
            }
        }

        dist[sr][sc] = 0;
        q.add(new tuple(0, sr, sc));

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        while (!q.isEmpty()) {
            tuple curr = q.poll();
            int dis = curr.first;
            int r = curr.second;
            int c = curr.third;

            for (int i = 0; i < 4; i++) {
                int newr = r + dr[i];
                int newc = c + dc[i];
                if (newr >= 0 && newr < n && newc >= 0 && newc < m
                        && mat[newr][newc] == 1
                        && dis + 1 < dist[newr][newc]) {
                    dist[newr][newc] = dis + 1;
                    if (newr == drDest && newc == dcDest) {
                        return dis + 1;
                    }
                    q.add(new tuple(dis + 1, newr, newc));
                }
            }
        }

        return -1;
    }

    class tuple {
        int first;
        int second;
        int third;

        tuple(int _first, int _second, int _third) {
            this.first = _first;
            this.second = _second;
            this.third = _third;
        }
    }
}
