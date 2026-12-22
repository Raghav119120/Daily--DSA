//GFG t.c ->O(V+E) s.c ->O(V)
class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int v = adj.size();
        int[] vis = new int[v];
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<v;i++){
            if(vis[i] == 0){
                dfs(i,vis,st,adj);
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int i=0;
        while(!st.isEmpty()){
            ans.add(st.pop());
        }
        return ans;
    }
    private static void dfs(int node,int[] vis,Stack<Integer> st,
        ArrayList<ArrayList<Integer>> adj){
            vis[node] = 1;
            for(int it : adj.get(node)){
                if(vis[it] == 0){
                    dfs(it,vis,st,adj);
                }
            }
            st.push(node);
        }
}
