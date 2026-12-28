class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int maxLength=0;
        int maxfreq=0;
        int j=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            freq[ch-'A']++;
            maxfreq = Math.max(maxfreq, freq[ch - 'A']);
            while(((i-j+1)-maxfreq)>k){
                //window becomes invalid, shrink window
                char c=s.charAt(j);
                freq[c-'A']--;
                j++;
            }
            int window=i-j+1;
            maxLength=Math.max(maxLength,window);
        }
        return maxLength;
    }
}