class Solution {
    public boolean canJump(int[] nums) {
        int n=nums.length;
        Boolean[] dp=new Boolean[n];
        Arrays.fill(dp,null);
        return solve(0,nums,dp);
    }
    public boolean solve(int i,int[] nums,Boolean[] dp){
        if(i==nums.length-1){
            return true;
        }
        if(i>=nums.length){
            return false;
        }
        if(dp[i]!=null){
            return dp[i];
        }
        for(int j=1;j<=nums[i] && i+j<nums.length;j++){
            if(solve(i+j,nums,dp)){
                dp[i]=true;
                return dp[i];
            }
        }
        dp[i]=false;
        return dp[i];
    }
}