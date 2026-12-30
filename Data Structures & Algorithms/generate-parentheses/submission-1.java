class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(n, "", 0, 0, result);
        return result;
    }

    public void backtrack(int n, String string, int open, int close, List<String> result) {

        if (string.length() == 2*n) {
            if (open == close) {
                result.add(string);
            }

            return;
        }

        if (open < n) {
            backtrack(n, string + '(', open+1, close, result);
        }
        if (close < open) {
            backtrack(n, string + ')', open, close+1, result);
        }
    }
}
