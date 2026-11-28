class Solution {
    public int missingNumber(int[] nums) {
      int i=0;
      Arrays.sort(nums);
      int firstNumber = nums[0];
      int missingNumber = nums.length;
        if (firstNumber != 0) {
            missingNumber = 0;
        } else {
            for (int j=0; j< nums.length-1; j++) {
                if (nums[j + 1] != nums[j] + 1) {
                    missingNumber = nums[j] + 1;
                    break;
                }
            }
        }

        return missingNumber;
    }
}
