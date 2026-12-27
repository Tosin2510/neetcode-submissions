class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, candidates, target, 0, new ArrayList<>(), result);
        return result;
    }

    private void backtrack(int index, int[] candidates, int target, int total, List<Integer> currentCombination, List<List<Integer>> result) {
        if (total == target) {
            result.add(new ArrayList<>(currentCombination));
            return;
        }

        if (index == candidates.length || total > target) {
            return;
        }

        currentCombination.add(candidates[index]);
        backtrack(index+1, candidates, target, total + candidates[index], currentCombination, result);
        currentCombination.remove(currentCombination.size() - 1);

        int nextIndex = index + 1;
        while (nextIndex < candidates.length && candidates[index] == candidates[nextIndex]) {
            nextIndex++;
        }

        backtrack(nextIndex, candidates, target, total, currentCombination, result);
    }
}
