//lc 1992 t.c ->O(n*m) s.c ->O(1)
class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j] == 0) continue;
                if(i>0 && land[i-1][j] == 1) continue;
                if(j>0 && land[i][j-1] == 1) continue;

                int r = i, c = j;
                while(r+1<n && land[r+1][j] == 1) r++;
                while(c+1<m && land[i][c+1] == 1) c++;

                res.add(new int[]{i,j,r,c});
            }
        }
        return res.toArray(new int[0][]);

    }
}
