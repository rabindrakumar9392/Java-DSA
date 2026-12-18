import java.util.*;

class Solution {
    public int[] findEvenNumbers(int[] digits) {
        Set<Integer> st = new TreeSet<>();
        boolean[] vis = new boolean[digits.length];
        
        threeevendigit(0, 0, digits, vis, st);
        int[] ans = new int[st.size()];
        int idx = 0;
        for (int num : st) {
         ans[idx++] = num;
        }
        return ans;
    }

    void threeevendigit(int count, int n, int[] nums, boolean[] vis, Set<Integer> st) {
        if (count == 3) {
            if (n >= 100 && n % 2 == 0) {
                st.add(n);
            }
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (vis[i] == false) {
                vis[i] = true;
                threeevendigit(count + 1, n * 10 + nums[i], nums, vis, st);
                vis[i] = false;
            }
        }
    }
}
