//GFG t.c ->O(n+2E)+O(n) and s.c ->O(n)+O(n) = O(n)
import java.util.*;
class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int V = (adj == null) ? 0 : adj.size();
        if (V <= 0) {
            return false;
        }
        boolean[] vis = new boolean[V];
        for(int i=0;i<V;i++){
            vis[i] = false;
        }   
        for(int i=0;i<V;i++){
            if(vis[i] == false){
                if(checkforCycle(i,adj,vis)) return true;
            }
        }
        return false;
    }
    public boolean checkforCycle(int src,ArrayList<ArrayList<Integer>> adj,boolean[] vis){
        vis[src] = true;
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(src,-1));
        while(!q.isEmpty()){
            Pair curr = q.poll();
            int node = curr.first;
            int parent = curr.second;
            
            for(int adjNode : adj.get(node)){
                if(vis[adjNode] == false){
                    vis[adjNode] = true;
                    q.add(new Pair(adjNode,node));
                }
                else if(parent!=adjNode){
                    return true;
                }
            }
        }
        return false;
    }
    class Pair{
        int first;
        int second;
        Pair(int first,int second){
            this.first = first;
            this.second = second;
        }
    }
}





//DFS approach
// import java.util.*;
// class Solution {
//     public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
//         // Code here
//         int V = (adj == null) ? 0 : adj.size();
//         if (V <= 0) {
//             return false;
//         }
//         boolean[] vis = new boolean[V];
//         for(int i=0;i<V;i++){
//             vis[i] = false;
//         }   
//         for(int i=0;i<V;i++){
//             if(vis[i] == false){
//                 if(checkforCycle(i,adj,vis)) return true;
//             }
//         }
//         return false;
//     }
//     public boolean checkforCycle(int src,ArrayList<ArrayList<Integer>> adj,boolean[] vis){
//         vis[src] = true;
//         Queue<Pair> q = new LinkedList<>();
//         q.add(new Pair(src,-1));
//         while(!q.isEmpty()){
//             Pair curr = q.poll();
//             int node = curr.first;
//             int parent = curr.second;
            
//             for(int adjNode : adj.get(node)){
//                 if(vis[adjNode] == false){
//                     vis[adjNode] = true;
//                     q.add(new Pair(adjNode,node));
//                 }
//                 else if(parent!=adjNode){
//                     return true;
//                 }
//             }
//         }
//         return false;
//     }
//     class Pair{
//         int first;
//         int second;
//         Pair(int first,int second){
//             this.first = first;
//             this.second = second;
//         }
//     }
// }



//dfs t.c ->O(n+2E)+O(n) and s.c ->O(n)+O(n) = O(n)
import java.util.*;
class Solution {
    public boolean isCycle(ArrayList<ArrayList<Integer>> adj) {
        // Code here
        int V = (adj == null) ? 0 : adj.size();
        if (V <= 0) {
            return false;
        }
        int[] vis = new int[V];
        for(int i=0;i<V;i++){
            if(vis[i] == 0){
                if(dfs(i,-1,vis,adj) == true){
                    return true;
                }
            }
        }
        return false;
    }
    private boolean dfs(int node,int parent,int[] vis,ArrayList<ArrayList<Integer>> adj){
        vis[node] = 1;
        for(int adjNode : adj.get(node)){
            if(vis[adjNode] == 0){
                if(dfs(adjNode,node,vis,adj) == true){
                    return true;
                }
            }
            else if(adjNode!=parent) return true;
        }
        return false;
    }
}
