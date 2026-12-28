//GFG t.c ->O(L+K+E) and s.c ->O(k)
class Solution {
    public String findOrder(String[] words) {
        // code here
        List<List<Integer>> adj = new ArrayList<>();
        int n = words.length;
        int k = 26; 
        boolean[] present = new boolean[k];
        for (String w : words) {
            for (int i = 0; i < w.length(); i++) {
                present[w.charAt(i) - 'a'] = true;
            }
        }
        int presentCount = 0;
        for (boolean p : present) {
            if (p) presentCount++;
        }

        for (int i = 0; i < k; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n - 1; i++) {
            String s1 = words[i];
            String s2 = words[i + 1];
            int len = Math.min(s1.length(), s2.length()); 
            boolean foundDiff = false;
            for (int ptr = 0; ptr < len; ptr++) { 
                if (s1.charAt(ptr) != s2.charAt(ptr)) {
                    adj.get(s1.charAt(ptr) - 'a').add(s2.charAt(ptr) - 'a');
                    foundDiff = true;
                    break;
                }
            }
            if (!foundDiff && s1.length() > s2.length()) { 
                return "";
            }
        }

        List<Integer> topo = topoSort(k, adj); 
        String ans = ""; 
        for (int it : topo) {
            if (present[it]) { 
                ans = ans + (char) (it + (int) ('a'));
            }
        }
        return ans.length() == presentCount ? ans : ""; 
    }

    private List<Integer> topoSort(int v, List<List<Integer>> adj) {
        int[] indegree = new int[v];
        for (int i = 0; i < v; i++) {
            for (int it : adj.get(i)) {
                indegree[it]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < v; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }
        List<Integer> topo = new ArrayList<>();
        while (!q.isEmpty()) {
            int node = q.peek();
            q.remove();
            topo.add(node);
            for (int it : adj.get(node)) {
                indegree[it]--;
                if (indegree[it] == 0) q.add(it);
            }
        }
        return topo;
    }
}
