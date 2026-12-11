class Solution {
    public int maxArea(int[] heights) {
     int i=0;
     int j = heights.length - 1;
     int maxPossibleArea = 0;

     while (i<j) {
        int width = j-i;
        int height = Math.min(heights[i], heights[j]);
        maxPossibleArea = Math.max(maxPossibleArea, width * height);

        if (heights[i] < heights[j]) {
            i++;
        } else {
            j--;
        }
     }

     return maxPossibleArea;
    }
}
