class Solution {
    int[] dp=new int[100];
;    public int climbStairs(int n) {
        if(n<0) return 0;
        if(n==0) return 1;
        if(dp[n] != 0){
            return dp[n];
        }
        int a1=climbStairs(n-1);
        int a2=climbStairs(n-2);
        int ans=a1+a2;
        dp[n]=ans;
        return ans;

    }
}