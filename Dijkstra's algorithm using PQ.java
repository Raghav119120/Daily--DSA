//lc GFG

// In an interview, keep it crisp, structured, and trade-off focused. You can deliver it in 30–40 seconds:
// "We don't actually need a HashSet or TreeSet for Dijkstra here. Since the nodes are indexed 0 to V - 1, a dist[] array already tracks our best-known distances in 
// O
// (
// 1
// )
// O(1), and a min-heap (PriorityQueue) handles extracting the minimum-distance node.

// The only reason people sometimes use a balanced BST like std::set in C++ is to erase stale (distance, node) entries when a shorter path is found. In Java, we avoid TreeSet because if two different nodes share the same distance, a distance-only comparator treats them as duplicates and drops one—and calling pq.remove() on a PriorityQueue takes 
// O
// (
// V
// )
// O(V) time. Instead, we use lazy deletion: we simply push the updated (newDist, node) pair and skip any popped entry where d > dist[node]. That keeps the time complexity at 
// O
// (
// (
// V
// +
// E
// )
// log
// ⁡
// V
// )
// O((V+E)logV) with clean, simple code.
class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {
        // code here
        
        int v = adj.size();
        
        
        
        
        
        
        PriorityQueue<pair> pq = new PriorityQueue<pair>((a,b) -> Integer.compare(a.distance,b.distance));
        int[] dist = new int[v];
        Arrays.fill(dist,(int)1e9);
        dist[src] = 0;
        pq.add(new pair(0,src));
        while(pq.size()!=0){
            pair curr = pq.poll();
            int side = curr.distance;
            int node = curr.node;
            if(side>dist[node]) continue;
            for(int i=0;i<adj.get(node).size();i++){
                int edgeWeight = adj.get(node).get(i).get(1);
                
                int adjNode = adj.get(node).get(i).get(0);
                if(side + edgeWeight<dist[adjNode]){
                    dist[adjNode] = side + edgeWeight;
                    pq.add(new pair(dist[adjNode],adjNode));
                }
            }
        }
        ArrayList<Integer> res = new ArrayList<>(v);
        for(int d : dist){
            res.add(d);
        }
        return res;
    }
    class pair{
        int distance;
        int node;
        pair(int distance,int node){
            this.distance = distance;
            this.node = node;
        }
    }
}
