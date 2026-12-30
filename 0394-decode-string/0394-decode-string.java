import java.util.*;

class Solution {
    public String decodeString(String s) {
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (ch != ']') {
                st.push(ch);
            } else {
                String str = "";

                while (st.peek() != '[') {
                    str = st.pop() + str;
                }

                st.pop(); 

                int num = 0;
                int mul = 1;

                while (!st.isEmpty() && Character.isDigit(st.peek())) {
                    num = num + (st.pop() - '0') * mul;
                    mul = mul * 10;
                }
                for (int i = 0; i < num; i++) {
                    for (char c : str.toCharArray()) {
                        st.push(c);
                    }
                }
            }
        }

        StringBuilder result = new StringBuilder();

        for (char ch : st) {
            result.append(ch);
        }

        return result.toString();
    }
}