//GFG t.c ->O(E log V) s.c ->O(n)
import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int src,
            int dest) {
        int n = adj.size();
        int[] dist = new int[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        dist[src] = 0;
        parent[src] = src;
        pq.add(new int[]{0, src});

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (u < 1 || u > n || d > dist[u]) continue;

            for (ArrayList<Integer> e : adj.get(u - 1)) {
                int v = e.get(0), w = e.get(1);
                if (v < 1 || v > n || dist[u] == Integer.MAX_VALUE) continue;

                int newDist = dist[u] + w;
                if (newDist < dist[v]) {
                    dist[v] = newDist;
                    parent[v] = u;
                    pq.add(new int[]{newDist, v});
                } else if (newDist == dist[v] && isLexSmaller(parent, src, u, parent[v], v)) {
                    parent[v] = u;
                    pq.add(new int[]{newDist, v});
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();
        if (dest < 1 || dest > n || dist[dest] == Integer.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }
        for (int cur = dest; cur != src; cur = parent[cur]) {
            if (cur == -1) {
                ans.clear();
                ans.add(-1);
                return ans;
            }
            ans.add(cur);
        }
        ans.add(src);
        Collections.reverse(ans);
        return ans;
    }

    private boolean isLexSmaller(int[] parent, int src, int candParent, int oldParent, int node) {
        if (oldParent == -1) return true;
        List<Integer> candPath = buildPath(parent, src, candParent, node);
        List<Integer> oldPath = buildPath(parent, src, oldParent, node);
        int len = Math.min(candPath.size(), oldPath.size());
        for (int i = 0; i < len; i++) {
            int cmp = Integer.compare(candPath.get(i), oldPath.get(i));
            if (cmp != 0) return cmp < 0;
        }
        return candPath.size() < oldPath.size();
    }

    private List<Integer> buildPath(int[] parent, int src, int prev, int node) {
        List<Integer> path = new ArrayList<>();
        path.add(node);
        int guard = parent.length;
        for (int cur = prev; cur != -1 && guard-- > 0; cur = parent[cur]) {
            path.add(cur);
            if (cur == src) break;
        }
        Collections.reverse(path);
        return path;
    }
}
