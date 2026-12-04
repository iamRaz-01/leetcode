class Solution {
    public int uniquePathsWithObstacles(int[][] obs) {
        int m = obs.length;
        int n = obs[0].length;
         int row = m-1 ;
         int col = n-1;
         int [][] dp = new int [m+1][n+1];
         for(int[] i :dp){
            Arrays.fill(i,-1);
         }
         return dp[0][0] = explore(row , col , obs,dp);

    }
    public int explore(int row , int col , int[][] obs, int[][] dp){
       if (row < 0 || col < 0)return  0;
       if(obs[row][col] == 1) return 0;
       if( row == 0 && col == 0) return 1;
       if(dp[row][col] != -1) return dp[row][col];
       return dp[row][col] = explore(row , col-1 , obs,dp) + explore(row-1 , col , obs,dp);
    }
}