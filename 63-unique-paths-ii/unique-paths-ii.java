class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length, n = obstacleGrid[0].length;
        // if(obstacleGrid[0][0]==1) return -1;
        int[][] dp = new int[m+1][n+1];
        dp[0][0] = 1;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(obstacleGrid[i][j]==1){
                    dp[i+1][j+1] = 0;
                }else if(i==0 && j==0){
                    dp[i+1][j+1] = 1;
                }else{
                    dp[i+1][j+1] = dp[i][j+1]+dp[i+1][j];
                }
            }
        }
        return dp[m][n];
    }
}