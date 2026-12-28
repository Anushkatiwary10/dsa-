class Solution {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }
        int[] need=new int[128];
        for(int i=0;i<t.length();i++){
            need[t.charAt(i)]++;
        }
        int j=0,res=Integer.MAX_VALUE,start=0;
        int[] have=new int[128];
        for(int i=0;i<s.length();i++){
            have[s.charAt(i)]++;
            while(solve(have,need)){
                int len=(i-j+1);
                if(len<res){
                    res=len;
                    start=j;
                }
                have[s.charAt(j)]--;
                j++;
            }
        }
        return res==Integer.MAX_VALUE?"":s.substring(start,start+res);
    }
    public boolean solve(int[] have,int[] needed){
        for(int i=0;i<128;i++){
            if(have[i]<needed[i]){
                return false;
            }
        }
        return true;
    }
}