class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0],nums[1]);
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
        int prev2=nums[start];
        int prev1=Math.max(nums[start],nums[start+1]);
        for(int ind=start+2;ind<=i;ind++){
            int pick=nums[ind]+prev2;
            int skip=prev1;
            int curr=Math.max(pick,skip);
            prev2=prev1;
            prev1=curr;
        }
        return prev1;
    }
}