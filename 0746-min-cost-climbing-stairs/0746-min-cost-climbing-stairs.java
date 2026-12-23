class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        return solve(n,cost,dp);
    }
    public int solve(int i,int[] cost,int[] dp){
        if(i<0){
            return 0;
        }
        if(i<=1){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int c1=cost[i-1]+solve(i-1,cost,dp);
        int c2=cost[i-2]+solve(i-2,cost,dp);
        dp[i]=Math.min(c1,c2);
        return dp[i];
    }
}