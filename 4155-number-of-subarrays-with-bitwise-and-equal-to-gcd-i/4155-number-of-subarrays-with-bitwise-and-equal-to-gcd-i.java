class Solution {
    static class State{
        int gcd;
        int and;
        long count;
        State(int a,int b,long c){
            and=a;
            gcd=b;
            count=c;
        }
    }
    private int gcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
    public long countSubarrays(int[] nums) {
        long ans=0;
        List<State> prev=new ArrayList<>();
        for(int x:nums){
            List<State> curr=new ArrayList<>();
            add(curr,x,x,1);
            for (State s : prev) {

                int newAnd = s.and & x;
                int newGcd = gcd(s.gcd, x);

                add(curr, newAnd, newGcd, s.count);
            }
            for (State s : curr) {
                if (s.and == s.gcd) {
                    ans += s.count;
                }
            }
            prev=curr;
        }
        return ans;
    }
    private void add(List<State> list, int and, int gcd, long count) {

        if (!list.isEmpty()) {

            State last = list.get(list.size() - 1);

            if (last.and == and && last.gcd == gcd) {
                last.count += count;
                return;
            }
        }

        list.add(new State(and, gcd, count));
    }
}