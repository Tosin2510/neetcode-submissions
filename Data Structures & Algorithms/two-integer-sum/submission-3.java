class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] numsArray = new int[2];
        for (int i=0; i<nums.length; i++) {
            for (int j=0; j<nums.length; j++) {
                if (i != j &&  nums[i]+ nums[j] == target) {
                    numsArray[0] = i;
                    numsArray[1] = j;
                }
            }
        }
        Arrays.sort(numsArray);
        return numsArray;
    }
}
