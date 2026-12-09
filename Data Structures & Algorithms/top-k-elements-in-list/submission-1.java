class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      HashMap<Integer, Integer> hashMap = new HashMap<>();
      for (int i=0; i<nums.length; i++) {
        hashMap.put(nums[i], hashMap.getOrDefault(nums[i],0) + 1);
      }
      List<Integer> keys = new ArrayList<>(hashMap.keySet());
      keys.sort((a,b)-> hashMap.get(b) - hashMap.get(a));
      int[] result = new int[k];
      for (int i=0; i<k; i++) {
        result[i] = keys.get(i);
      }

      return result;
    }
}
