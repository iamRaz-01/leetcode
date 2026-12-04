class Solution {
    public int uniquePaths(int m, int n) {
        int row = 0 ;
        int col = 0; 
        int [][] arr =  new int [m+1][n+1];
        for(int [] i : arr){
            Arrays.fill(i,-1);
        }
        return arr[m][n] = explore(row , col , m , n,arr);
    }
    public int explore(int row , int col , int m , int n,int[][]dp){
        if(row == m || col == n ) return 0 ;
        if(row == m-1 && col  == n-1)return 1;
        if(dp[row][col]!=-1) return dp[row][col];
        return dp[row][col] = explore(row,col+1,m,n,dp) + explore(row+1,col,m,n,dp);
    }
}