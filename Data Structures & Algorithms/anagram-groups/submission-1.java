class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       int i;
       Map<String, List<String>> hashMap = new HashMap<>();
       for (i = 0; i < strs.length; i++) {
        String wordInString = strs[i];
        char[] character = wordInString.toCharArray();
        Arrays.sort(character);

        String key = new String(character);

        hashMap.putIfAbsent(key, new ArrayList<>());

        hashMap.get(key).add(wordInString);
       }

       return new ArrayList<>(hashMap.values());
    }
}
