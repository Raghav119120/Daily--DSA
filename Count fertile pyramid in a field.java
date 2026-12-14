//lc 2088 t.c  and s.c O(R*C)
class Solution {
    public int countPyramids(int[][] grid) {
        if(grid == null || grid.length == 0 || grid[0].length == 0){
            return 0;
        }
        int row = grid.length;
        int col = grid[0].length;
        int ans = 0;
        int[][] dp = new int[row][col];
        for (int i = 0; i < row; i++) {
            Arrays.fill(dp[i], -1);
        }
        for(int i=row - 1;i>=0;i--){
            for(int j=0;j<col;j++){
                if(grid[i][j] == 0){
                    dp[i][j] = -1;
                }
                else if(i+1>=row || j-1<0 || j+1>=col){
                    dp[i][j] = 0;
                }
                else{
                    dp[i][j] = 1+Math.min(dp[i+1][j-1],Math.min(dp[i+1][j],dp [i+1][j+1]));
                        
                    
                    ans+= dp[i][j];
                }
            }
        }
        

        int[][] down = new int[row][col];
        for (int i = 0; i < row; i++) {
            Arrays.fill(down[i], -1);
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(grid[i][j] == 0 ){
                    down[i][j] = -1;
                }
                else if(i - 1 < 0 || j - 1 < 0 || j + 1 >= col){
                    down[i][j] = 0;
                }
                else{
                    down[i][j] = 1+Math.min(down[i-1][j-1],Math.min(down[i-1][j],down[i-1][j+1]));

                    ans += down[i][j];
                }
                
            }
        }
        return ans;

    }
    
}
