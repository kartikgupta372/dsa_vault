class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();

        for (String token : tokens) {
            if (!isOperator(token)) {
                st.push(Integer.parseInt(token));
            } else {
                int b = st.pop();
                int a = st.pop();
                int total = 0;

                if (token.equals("+")) total = a + b;
                if (token.equals("-")) total = a - b;
                if (token.equals("*")) total = a * b;
                if (token.equals("/")) total = a / b;

                st.push(total);
            }
        }

        return st.pop();
    }

    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-")
            || token.equals("*") || token.equals("/");
    }
}