class Solution {
    public int majorityElement(int[] nums) {
        int majority=-1;
        int counter=0;
        for(int i=0;i<nums.length;i++){
            if(counter==0){
                majority=nums[i];

            }
            if(majority!=nums[i]){
                counter--;
            }else{
                counter++;
            }
        } 
        return majority;
    }
}