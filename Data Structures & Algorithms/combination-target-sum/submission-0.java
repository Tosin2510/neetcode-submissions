class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {  
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, target, 0, new ArrayList<>(), 0, result);
        return result;
    }

    private void backtrack(int[] nums, int target, int index, List<Integer> currentCombination, int total, List<List<Integer>> result) {
        if (total == target) {
            result.add(new ArrayList<> (currentCombination));
            return;
        }

        if (index >= nums.length || total > target) {
            return;
        }

         backtrack(nums, target, index + 1,  new ArrayList<>(currentCombination), total, result);

        currentCombination.add(nums[index]);

        backtrack(nums, target, index, new ArrayList<>(currentCombination), total + nums[index], result);
    }
}
