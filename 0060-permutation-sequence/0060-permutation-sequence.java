class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> arr = new ArrayList<>();
        int f = 1;
        
        for (int i = 1; i < n; i++) {
            f = f * i;
            arr.add(i);
        }
        arr.add(n);
        String ans = "";
        k = k - 1;
        while (true) {
            ans += arr.get(k / f);
            arr.remove(k / f);
            if (arr.size() == 0) {
                break;
            }
            k = k % f;
            f = f / arr.size();
        }
        
        return ans;
    }
}
