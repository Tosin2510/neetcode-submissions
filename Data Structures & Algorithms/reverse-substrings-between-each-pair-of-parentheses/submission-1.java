class Solution {
    public String reverseParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        for (int i=0; i< s.length(); i++) {
            char num = s.charAt(i);

            if (num == '(') {
                stack.push(i);
            } else if (num == ')') {
                int startIndex = stack.pop();
                String subString = s.substring(startIndex+1, i);
                String reversedString = new StringBuilder(subString).reverse().toString();
                s = s.substring(0, startIndex+1) + reversedString + s.substring(i);
            }
        }

        String strippedString = "";
        for (int i=0; i< s.length(); i++) {
            char val = s.charAt(i);
            if (Character.isLetter(val)) {
                strippedString += val;
          }
        }

        return strippedString;
    }
}
