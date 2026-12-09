
import java.util.*;

class Solution {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        generate(0, nums, current, result);
        return result;
    }

    void generate(int index, int[] nums,
                  List<Integer> current,
                  List<List<Integer>> result) {
        // 1. Base case
        if(index == nums.length){
            result.add( new ArrayList<>(current));
            return;
        }  
        // 2. Pick current element
        current.add(nums[index]);
        generate(index+1, nums, current, result);
    
        // 4. Backtracking
        current.remove(current.size()-1);
        // 5. Skip current element
         generate(index+1, nums, current, result);
        

    }
}
