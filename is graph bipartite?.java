//lc 785 t.c ->O(n)+O(2E) s.c ->O(n) //BFS traversal
import java.util.*;
class Solution {
    
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color,-1);
        for(int i=0;i<n;i++){
            if(color[i] == -1){
                if(!check(i,graph,color)){
                    return false;
                }
            }
        }
        return true;
    }
    public boolean check(int start,int[][] graph,int[] color){
        Queue<Integer> q = new LinkedList<>();
        q.add(start);
        color[start] = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            

            for(int it : graph[node]){
                if(color[it] == -1){
                    color[it] = 1-color[node]; 
                    q.add(it);
                }
                else if(color[node] == color[it]) return false;
            }
        }
        return true;
    }
}


//DFS traversal t.c ->O(V+2E) s.c ->O(n)
import java.util.*;

class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!dfs(i, 0, graph, color)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean dfs(int node, int c, int[][] graph, int[] color) {
        color[node] = c;

        for (int neighbor : graph[node]) {
            if (color[neighbor] == -1) {
                if (!dfs(neighbor, 1 - c, graph, color)) {
                    return false;
                }
            } else if (color[neighbor] == color[node]) {
                return false;
            }
        }
        return true;
    }
}
