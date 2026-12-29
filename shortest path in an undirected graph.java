//GFG t.c ->O(V+E) and s.c ->O(V)
class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {
        // code here
        if (adj == null || adj.isEmpty()) return -1;
                int V = adj.size();
                if (src < 0 || src >= V || dest < 0 || dest >= V) return -1;
                if (src == dest) return 0;

                int[] dist = new int[V];
                Arrays.fill(dist, -1);

                Queue<Integer> q = new ArrayDeque<>();
                dist[src] = 0;
                q.offer(src);

                while (!q.isEmpty()) {
                    int node = q.poll();
                    for (int neighbor : adj.get(node)) {
                        if (neighbor >= 0 && neighbor < V && dist[neighbor] == -1) {
                            dist[neighbor] = dist[node] + 1;
                            if (neighbor == dest) {
                                return dist[neighbor];
                            }
                            q.offer(neighbor);
                        }
                    }
                }
                return -1;
    }
}
