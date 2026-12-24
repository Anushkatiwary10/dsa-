class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        int[] dp1=new int[n];
        int[] dp2=new int[n];
        Arrays.fill(dp1,-1);
        Arrays.fill(dp2,-1);
        int case1=solve(0,n-2,dp1,nums);
        int case2=solve(1,n-1,dp2,nums);
        return Math.max(case1,case2);
    }
    public int solve(int start,int i,int[] dp,int[] nums){
        if(i<start){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int pick=nums[i]+solve(start,i-2,dp,nums);
        int skip=solve(start,i-1,dp,nums);
        dp[i]=Math.max(pick,skip);
        return dp[i];
    }
}