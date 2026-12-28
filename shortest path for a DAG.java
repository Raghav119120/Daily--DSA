//GFG t.c and s.c are O(N+M) or O(V+E)
class Solution {
    static class Pair {
        int node;
        int weight;

        Pair(int node, int weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    public ArrayList<Integer> shortestPath(int V, int[][] edges) {
        // Code here
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            adj.get(u).add(new Pair(v, wt));
        }

        int[] vis = new int[V];
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < V; i++) {
            if (vis[i] == 0) {
                topoSort(i, adj, vis, stack);
            }
        }

        int INF = (int) 1e9;
        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[0] = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (dist[node] == INF) continue;

            for (Pair edge : adj.get(node)) {
                int v = edge.node;
                int wt = edge.weight;
                if (dist[node] + wt < dist[v]) {
                    dist[v] = dist[node] + wt;
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            ans.add(dist[i] == INF ? -1 : dist[i]);
        }

        return ans;
    }

    private void topoSort(int node, ArrayList<ArrayList<Pair>> adj, int[] vis, ArrayDeque<Integer> stack) {
        vis[node] = 1;
        for (Pair edge : adj.get(node)) {
            if (vis[edge.node] == 0) {
                topoSort(edge.node, adj, vis, stack);
            }
        }
        stack.push(node);
    }
}
