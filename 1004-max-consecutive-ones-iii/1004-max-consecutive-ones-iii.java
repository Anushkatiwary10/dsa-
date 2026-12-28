class Solution {
    public int longestOnes(int[] nums, int k) {
        int co=0,zeroes=0,j=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                co++;
            }
            if(nums[i]==0){
                zeroes++;
            }
            while(((i-j+1)-co)>k){
                if(nums[j]==1){
                    co--;
                }else{
                    zeroes--;
                }
                j++;
            }
            max=Math.max(max,(i-j+1));
        }
            return max;
        }
    
}