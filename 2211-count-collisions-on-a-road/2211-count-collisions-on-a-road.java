class Solution {
    public int countCollisions(String directions) {

        int n = directions.length();
        Stack<Integer> st = new Stack<>();
        int[] arr = new int[n];
        Arrays.fill(arr, 0);

        for (int i = 0; i < n; i++) {

            char ch = directions.charAt(i);

            if (ch == 'L') {

                if (!st.isEmpty() && directions.charAt(st.peek()) == 'R') {
                    arr[st.pop()] = 1;
                    arr[i] = 1;
                    ch = 'S';
                }
                else if (!st.isEmpty() &&
                         (directions.charAt(st.peek()) == 'S' || arr[st.peek()] == 1)) {
                    arr[i] = 1;
                    ch = 'S';
                }
            }

            if (ch == 'S') {

                while (!st.isEmpty() &&
                       directions.charAt(st.peek()) == 'R' &&
                       arr[st.peek()] == 0) {

                    arr[st.pop()] = 1;
                }
            }

            st.push(i);
        }

        int count = 0;

        for (int i = 0; i < n; i++) {
            count += arr[i];
        }

        return count;
    }
}