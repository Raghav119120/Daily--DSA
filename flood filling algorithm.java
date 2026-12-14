//gfg t.c ->O(R*C) and s.c -> O(R*C)+O(R*C)
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        // code here
        if (image == null || image.length == 0 || image[0].length == 0) {
                return image;
        }
        int inicolor = image[sr][sc];
        int[][] ans = image;
        int[] delrow = {-1,0,1,0};
        int[] delcol = {0,1,0,-1};
        dfs(sr,sc,ans,image,newColor,delrow,delcol,inicolor);
        return ans;
    }
    private void dfs(int row,int column,int[][] ans,int[][] image,int newColor,int delrow[],int delcol[],int inicolor){
        ans[row][column] = newColor;
        int n = image.length;
        int m = image[0].length;
        for(int i=0;i<4;i++){
            int nrow = row+delrow[i];
            int ncol = column+delcol[i];
            if(nrow>= 0 && nrow<n && ncol>=0 && ncol<m && image[nrow][ncol] == inicolor && ans[nrow][ncol]!=newColor){
                dfs(nrow,ncol,ans,image,newColor,delrow,delcol,inicolor);
            }
        }
    }
}

//user input
import java.util.Scanner;

public class Main {
    public static int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        if (image == null || image.length == 0 || image[0].length == 0) {
            return image;
        }

        int inicolor = image[sr][sc];
        int[][] ans = image;
        int[] delrow = {-1, 0, 1, 0};
        int[] delcol = {0, 1, 0, -1};

        dfs(sr, sc, ans, image, newColor, delrow, delcol, inicolor);
        return ans;
    }

    private static void dfs(
        int row,
        int column,
        int[][] ans,
        int[][] image,
        int newColor,
        int[] delrow,
        int[] delcol,
        int inicolor
    ) {
        ans[row][column] = newColor;
        int n = image.length;
        int m = image[0].length;

        for (int i = 0; i < 4; i++) {
            int nrow = row + delrow[i];
            int ncol = column + delcol[i];

            if (
                nrow >= 0 && nrow < n &&
                ncol >= 0 && ncol < m &&
                image[nrow][ncol] == inicolor &&
                ans[nrow][ncol] != newColor
            ) {
                dfs(nrow, ncol, ans, image, newColor, delrow, delcol, inicolor);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }
        int row = sc.nextInt();
        int col = sc.nextInt();

        int[][] image = new int[row][col];
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                image[i][j] = sc.nextInt();
            }
        }

        int sr = sc.nextInt();
        int scCol = sc.nextInt();
        int newColor = sc.nextInt();

        int[][] result = floodFill(image, sr, scCol, newColor);

        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[0].length; j++) {
                System.out.print(result[i][j]);
                if (j < result[0].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
