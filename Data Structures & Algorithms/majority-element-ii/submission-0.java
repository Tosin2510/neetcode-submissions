class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> hashMap = new HashMap<>();
        int times = nums.length/3;
        List<Integer> result = new ArrayList<>();

        for (int i=0; i< nums.length; i++) {
            int num = nums[i];

            hashMap.put(num, hashMap.getOrDefault(num, 0) + 1);
        }

        for (int key: hashMap.keySet()) {
            if (hashMap.get(key) > times) {
                result.add(key);
            }
        }

        return result;
    }
}