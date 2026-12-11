//lc - 547 t.c ->O(n)+(V+2E) s.c ->O(n)+O(n)
//with the user input 
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt(); // Number of cities (n x n matrix)
        int[][] isConnected = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                isConnected[i][j] = sc.nextInt();
            }
        }

        int provinces = findCircleNum(isConnected);
        System.out.println(provinces);

        sc.close();
    }

    public static int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] visited = new boolean[n];
        int provinces = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                provinces++;
                dfs(i, isConnected, visited);
            }
        }

        return provinces;
    }

    private static void dfs(int city, int[][] isConnected, boolean[] visited) {
        visited[city] = true;
        for (int next = 0; next < isConnected.length; next++) {
            if (isConnected[city][next] == 1 && !visited[next]) {
                dfs(next, isConnected, visited);
            }
        }
    }
}



//leetcode version
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int V = isConnected.length;
        ArrayList<ArrayList<Integer>> adjLis = new ArrayList<>();
        for(int i=0;i<V;i++){
            adjLis.add(new ArrayList<Integer>());
        }
        for(int i=0;i<V;i++){
            for(int j=i+1;j<V;j++){
                if(isConnected[i][j] ==  1){
                    adjLis.get(i).add(j);
                    adjLis.get(j).add(i);
                }
            }
        }
        int[] vis = new int[V];
        int count = 0;
        for(int i=0;i<V;i++){
            if(vis[i] == 0){
                count++;
                dfs(i,adjLis,vis);
            }
        }
        return count;
    }
    private static void dfs(int node, ArrayList<ArrayList<Integer>> adjLis,int vis[]){
        vis[node] = 1;
        for(Integer it : adjLis.get(node)){
            if(vis[it] == 0){
                
                dfs(it,adjLis,vis);
            }
        }
    }
}
