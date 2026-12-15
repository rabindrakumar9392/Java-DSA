class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ansList = new ArrayList<>();
        backtrack(ansList, new ArrayList<>(), nums);
        return ansList;
    }

    private void backtrack(List<List<Integer>> ansList, ArrayList<Integer> tempList, int[] nums) {
        // If we match the length, it is a permutation
        if (tempList.size() == nums.length) {
            ansList.add(new ArrayList<>(tempList));
            return;
        }
        
        for (int number : nums) {
            // Skip if we get the same element
            if (tempList.contains(number)) {
                continue;
            }
            // Add the new element
            tempList.add(number);

            // Go back to try other elements
            backtrack(ansList, tempList, nums);
            
            // Remove the element
            tempList.remove(tempList.size() - 1);
        }
    }
}
