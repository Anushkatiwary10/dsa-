class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int[][] dp=new int[n][3];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,2,prices,dp);
    }
    public int solve(int i,int k,int[] prices,int[][] dp){
        if(k==0){
            return 0;
        }
        if(i==prices.length){
            return 0;
        }
        if(dp[i][k]!=-1){
            return dp[i][k];
        }
        if(k==2){
            return dp[i][k]=Math.max(solve(i+1,k-1,prices,dp)-prices[i],solve(i+1,k,prices,dp));
        }
        else{
            return dp[i][k]=Math.max(solve(i+1,k-1,prices,dp)+prices[i],solve(i+1,k,prices,dp));
        }
    }
}