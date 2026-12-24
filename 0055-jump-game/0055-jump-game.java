class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        int[] dp=new int[n];
        Arrays.fill(dp,-1);
        return solve(0,nums,dp);
    }
    public boolean solve(int i,int[] nums,int[] dp){
        if(i==nums.length-1){
            return true;
        }
        if(i>=nums.length){
            return false;
        }
        if(dp[i]!=-1){
            return dp[i]==1;
        }
        for(int j=1;j<=nums[i] && i+j<nums.length;j++){
            if(solve(i+j,nums,dp)){
                dp[i]=1;
                return true;
            }
        }
        dp[i]=0;
        return false;
    }
}