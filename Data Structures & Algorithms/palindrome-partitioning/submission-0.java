class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        for (int i=0; i < s.length(); i++) {
            backtrack(s, 0, i, new ArrayList<>(), result);
        }
        return result;
    }

    private void backtrack(String s, int start, int end, List<String> current, List<List<String>> result) {
        String currentSubstring = s.substring(start, end+1);
        if (!isPalindrome(currentSubstring)) {
            return;
        }

        current.add(currentSubstring);

        if (end == s.length() - 1) {
            result.add(new ArrayList<>(current));
        } else {
            for (int i = end+1; i < s.length(); i++) {
                backtrack(s, end+1, i, new ArrayList<>(current), result);
            }
        }
    }

    boolean isPalindrome(String currentSubstring) {
        int i=0;
        int j = currentSubstring.length() -1;

        while (i < j) {
            if (currentSubstring.charAt(i) != currentSubstring.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }

        return true;
    }
}