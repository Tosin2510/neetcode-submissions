class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, nums, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int i, int[] nums, List<Integer> soln, List<List<Integer>> result) {
        int n = nums.length;
        if (i == n) {
            result.add(new ArrayList<>(soln));
            return;
        }

        backtrack(i+1, nums, new ArrayList<>(soln), result);

        soln.add(nums[i]);
        backtrack(i+1, nums, new ArrayList<>(soln), result);
        // soln.remove(soln.size() - 1);
    }
}
