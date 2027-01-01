
class Solution {
    public String removeDuplicates(String s, int k) {

        Stack<Character> st = new Stack<>();
        Stack<Integer> count = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!st.isEmpty() && st.peek() == ch) {
                st.push(ch);
                count.push(count.peek() + 1);
            } else {
                st.push(ch);
                count.push(1);
            }

            if (count.peek() == k) {
                for (int i = 0; i < k; i++) {
                    st.pop();
                    count.pop();
                }
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}
