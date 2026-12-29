class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
         List<List<Integer>> result = new ArrayList<>();
         backtrack(0, nums, new ArrayList<>(), result);
         return result;
    }

    private void backtrack(int i, int[] nums, List<Integer> currentSubset, List<List<Integer>> result) {
        Arrays.sort(nums);
        if (i == nums.length) {
            if (!result.contains(currentSubset)) {
                result.add(new ArrayList<>(currentSubset));
            }
            return;
        }

        backtrack(i+1, nums, new ArrayList<>(currentSubset), result);

            currentSubset.add(nums[i]);
            backtrack(i+1, nums, new ArrayList<>(currentSubset), result);
    }
}
