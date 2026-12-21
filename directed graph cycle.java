//GFG t.c ->O(V+E) s.c ->O(2n)
class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int V = adj.size();
        int[] vis = new int[V];
        int[] pathvis = new int[V];
        for(int i=0;i<V;i++){
            if(vis[i] == 0){
                if(dfs(i,adj,vis,pathvis)) return true;
            }
        }
        return false;
    }
    private boolean dfs(int node,ArrayList<ArrayList<Integer>> adj,int[] vis,int[] pathvis){
        vis[node] = 1;
        pathvis[node] = 1;
        for(int it : adj.get(node)){
            if(vis[it] == 0){
                if(dfs(it,adj,vis,pathvis) == true){
                    return true;
                }
            }
            
            else if(pathvis[it] == 1){
                return true;
            } 
        }
        pathvis[node] = 0;
        return false;
    }
}
