class Solution {
    public int deleteAndEarn(int[] nums) {
        int max=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        int[] points=new int[max+1];
        for(int n:nums){
            points[n]+=n;
        }
        int[] dp=new int[max+1];
        Arrays.fill(dp,-1);
        return solve(0,points,dp);
    }
    public int solve(int i,int[] points,int[] dp){
        if(i>=points.length){
            return 0;
        }
        if(dp[i]!=-1){
            return dp[i];
        }
        int keep=solve(i+1,points,dp);
        int delete=points[i]+solve(i+2,points,dp);
        dp[i]=Math.max(keep,delete);
        return dp[i];
    }
}