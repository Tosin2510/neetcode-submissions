class Solution {
    public int missingNumber(int[] nums) {
      int i=0;
      while(i < nums.length) {
        int correctIndex = nums[i];
        if (correctIndex < nums.length && correctIndex != i) {
            int temp = correctIndex;
            nums[i] = nums[correctIndex];
            nums[correctIndex] = temp;
        } else {
            i++;
        }
      }

      for (int index = 0; index < nums.length; index++) {
        if (index != nums[index]) {
            return index;
        }
      }

      return nums.length;
    }
}
