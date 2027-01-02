//lc 1631 t.c ->O(N*M(log(N*M)) and s.c ->O(N*M)
import java.util.*;
class Solution {
    public int minimumEffortPath(int[][] heights) {
        
        PriorityQueue<tuple> q = new PriorityQueue<tuple>((x,y) -> Integer.compare(x.first,y.first));
        int n = heights.length;
        int m = heights[0].length;
        int[][] dist = new int[n][m];
        for (int i = 0; i < n; i++) {
            
                Arrays.fill(dist[i],(int) 1e9);
            
        }

        dist[0][0] = 0;
        q.add(new tuple(0, 0,0));

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        while (q.size()!=0) {
            tuple curr = q.poll();
            int dis = curr.first;
            int r = curr.second;
            int c = curr.third;
            if (dis > dist[r][c]) continue;
            if(r == n-1 && c == m-1) return dis;
            for (int i = 0; i < 4; i++) {
                int newr = r + dr[i];
                int newc = c + dc[i];
                if (newr >= 0 && newr < n && newc >= 0 && newc < m) {
                    int newEffort = Math.max(Math.abs(heights[r][c]-heights[newr][newc]),dis);
                    if(newEffort<dist[newr][newc]){
                        dist[newr][newc] = newEffort;
                        q.add(new tuple(newEffort, newr, newc));
                    }
                }
            }
        }

        return 0;
    }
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
    
