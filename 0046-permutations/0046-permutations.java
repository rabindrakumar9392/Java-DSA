class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        Set<Integer> set = new HashSet<>();
        
        backtrack(nums, ans, temp, set);
        return ans;
    }

    private void backtrack(int[] arr, List<List<Integer>> ans, List<Integer> temp, Set<Integer> st) {
        if (temp.size() == arr.length) {
            ans.add(new ArrayList<>(temp)); // Create a new copy of temp
            return;
        }
        
        for (int i = 0; i < arr.length; i++) {
            if (!st.contains(arr[i])) {
                temp.add(arr[i]);
                st.add(arr[i]);
                
                backtrack(arr, ans, temp, st);
                
                // Backtrack: remove the last added element
                st.remove(temp.get(temp.size() - 1));
                temp.remove(temp.size() - 1);
            }
        }
    }
}
