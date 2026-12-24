//lc 207 and 210 t.c ->O(V+E) s.c ->O(V+E)
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int v = adj.size();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        // int n = prerequisites.length;
        // for(int i=0;i<n;i++){
        //     adj.get(prerequisites[i][0]).add(prerequisites[i][1]);
        // }
        int[] indegree = new int[numCourses];
        
            for(int[] it: prerequisites){
                int course = it[0];
                int prereq = it[1];
                adj.get(prereq).add(course);
                indegree[course]++;
            }
        
        
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        //List<Integer> topo = new ArrayList<>();
        int vis = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            
            vis++;
            for(int it : adj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0) q.add(it);
            }
        }
        
        return vis == numCourses;
    }
}



//lc 210
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int v = adj.size();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        // int n = prerequisites.length;
        // for(int i=0;i<n;i++){
        //     adj.get(prerequisites[i][0]).add(prerequisites[i][1]);
        // }
        int[] indegree = new int[numCourses];
        
            for(int[] it: prerequisites){
                int course = it[0];
                int prereq = it[1];
                adj.get(prereq).add(course);
                indegree[course]++;
            }
        
        
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                q.add(i);
            }
        }
        //List<Integer> topo = new ArrayList<>();
        int[] order = new int[numCourses];
        int index = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            order[index++] = node;
            for(int it : adj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0) q.add(it);
            }
        }
        
        return index == numCourses ? order : new int[0];
    }
}
