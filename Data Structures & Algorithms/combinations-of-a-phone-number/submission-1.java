class Solution {
    private final Map<Character, List<Character>> hashMap =Map.of(
        '2', List.of('a', 'b', 'c'),
        '3', List.of('d', 'e', 'f'),
        '4', List.of('g', 'h', 'i'),
        '5', List.of('j', 'k', 'l'),
        '6', List.of('m', 'n', 'o'),
        '7', List.of('p', 'q', 'r', 's'),
        '8', List.of('t', 'u', 'v'),
        '9', List.of('w', 'x', 'y', 'z')
    );

    public List<String> letterCombinations(String digits) {

      List<String> result = new ArrayList<>();
      if (digits.isEmpty()) {
        return result;
      }

      backtrack(0, digits, new StringBuilder(), result);
      return result;
    }

    private void backtrack(int index, String digits, StringBuilder currentString, List<String> result) {
        if (currentString.length() == digits.length()) {
            result.add(currentString.toString());
            return;
        }
        List<Character> values = hashMap.get(digits.charAt(index));
        for (int i=0; i<values.size(); i++) {
            currentString.append(values.get(i));
            backtrack(index+1, digits, currentString, result);
            currentString.deleteCharAt(currentString.length()-1);
        }
    }
}
