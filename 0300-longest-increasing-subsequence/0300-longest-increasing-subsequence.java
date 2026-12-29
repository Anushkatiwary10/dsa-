class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int[][] dp=new int[n+1][n+1];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,-1,nums,dp);
    }
    public int solve(int i,int prev,int[] nums,int[][]dp) {
        if(i==nums.length){
            return 0;
        }
        if(dp[i][prev+1]!=-1){
            return dp[i][prev+1];
        }
        int c1=solve(i+1,prev,nums,dp);
        int c2=0;
        if(prev==-1 || nums[prev]<nums[i]){
            c2=1+solve(i+1,i,nums,dp);
        }
        return dp[i][prev+1]=Math.max(c1,c2);
    }
}