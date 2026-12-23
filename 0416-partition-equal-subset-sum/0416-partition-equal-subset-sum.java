class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=nums[i];
        }
        if(sum%2!=0){
            return false;
        }
        int target=sum/2;
        Boolean[][] dp = new Boolean[n][target + 1];
        return solve(n-1,nums,target,dp);

    }
    public boolean solve(int i,int[] nums,int target,Boolean[][] dp){
        if(target==0){
            return true;
        }
        if(i==0){
            return target==nums[0];
        }
        if(dp[i][target]!=null){
            return dp[i][target];
        }
        boolean notPick=solve(i-1,nums,target,dp);
        boolean pick=false;
        if(nums[i]<=target){
            pick=solve(i-1,nums,target-nums[i],dp);
        }
        return dp[i][target]=pick||notPick;
    }
}