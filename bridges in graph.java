//lc 1192 t.c ->O(V + 2E) s.c ->O(V+2E)+O(3n)
class Solution {
    private int timer = 1;
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            res.add(new ArrayList<>());
        }
        for(List<Integer> it : connections){
            int u = it.get(0);
            int v = it.get(1);
            res.get(u).add(v);
            res.get(v).add(u);
        }
        int[] vis = new int[n];
        int[] tin = new int[n];
        int[] low = new int[n];
        List<List<Integer>> l = new ArrayList<>();
        dfs(0,-1,vis,res,tin,low,l);
        return l;
    }
    private void dfs(int node,int parent,int[] vis,List<List<Integer>> res,int[] tin,int[] low,List<List<Integer>> l){
        vis[node] = 1;
        tin[node] = timer;
        low[node] = timer;
        timer++;
        for(Integer it : res.get(node)){
            if(it == parent) continue;
            if(vis[it] == 0){
                dfs(it,node,vis,res,tin,low,l);
                low[node] = Math.min(low[node],low[it]);
                if(low[it]>tin[node]){
                    l.add(Arrays.asList(it,node));
                }
            }
            else{
                low[node] = Math.min(low[node],low[it]);
            }
        }
    }
}
