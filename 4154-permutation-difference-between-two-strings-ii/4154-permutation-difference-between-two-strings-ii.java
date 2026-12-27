class Solution {
    public long findPermutationDifference(String s, String t) {
        long count=0;
        Queue<Integer>[] index=new LinkedList[26];
        for(int j=0;j<26;j++){
            index[j]=new LinkedList<>();
        }
        int i=0;
        while(i<s.length()){
            char c=s.charAt(i);
            index[c-'a'].offer(i);
            i++;
        }
        int j=0;
        while(j<s.length()){
            char c=t.charAt(j);
            int id=index[c-'a'].poll();
            count+=Math.abs(id-j);
            j++;
        }
        return count;
    }
}