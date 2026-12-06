class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      Map<String, List<String>> hashMap = new HashMap<>();
      for (int i=0; i< strs.length; i++) {
        String words = strs[i];
        char[] chars = words.toCharArray();
        Arrays.sort(chars);
        String key = new String(chars);

        if(!hashMap.containsKey(key)) {
            hashMap.put(key, new ArrayList<>());
        }
        hashMap.get(key).add(words);
      }

      return new ArrayList<>(hashMap.values());
    }
}
