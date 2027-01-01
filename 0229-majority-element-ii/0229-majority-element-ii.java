class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;

        int ele1 = 0, ele2 = 0;
        int cnt1 = 0, cnt2 = 0;

        // Step 1: Find potential candidates
        for (int i = 0; i < n; i++) {
            if (nums[i] == ele1) {
                cnt1++;
            }
            else if (nums[i] == ele2) {
                cnt2++;
            }
            else if (cnt1 == 0) {
                ele1 = nums[i];
                cnt1 = 1;
            }
            else if (cnt2 == 0) {
                ele2 = nums[i];
                cnt2 = 1;
            }
            else {
                cnt1--;
                cnt2--;
            }
        }

        // Step 2: Verify the candidates
        cnt1 = 0;
        cnt2 = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] == ele1) {
                cnt1++;
            }
            else if (nums[i] == ele2) {
                cnt2++;
            }
        }

        // Step 3: Store valid majority elements
        List<Integer> ans = new ArrayList<>();

        if (cnt1 > n / 3) {
            ans.add(ele1);
        }

        if (cnt2 > n / 3) {
            ans.add(ele2);
        }

        return ans;
    }
}