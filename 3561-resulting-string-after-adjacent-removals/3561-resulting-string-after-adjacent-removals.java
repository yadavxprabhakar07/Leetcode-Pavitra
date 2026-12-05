// import java.util.Stack;

// class Solution {
//     public String resultingString(String s) {
//         Stack<Character> st = new Stack<>();

//         for (int i = 0; i < s.length(); i++) {
//             char curr = s.charAt(i);

//             if (st.isEmpty()) {
//                 st.push(curr);
//             } else {
//                 char top = st.peek();

//                 if (Math.abs(top - curr) == 1 || Math.abs(top - curr) == 25) {
//                     st.pop();
//                 } else {
//                     st.push(curr);
//                 }
//             }
//         }

//         StringBuilder sb = new StringBuilder();

//         while (!st.isEmpty()) {
//             sb.append(st.pop());
//         }

//         return sb.reverse().toString();
//     }
class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (sb.length() == 0) {
                sb.append(curr);
            } else {
                char top = sb.charAt(sb.length() - 1);

                if (Math.abs(top - curr) == 1 || Math.abs(top - curr) == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                } else {
                    sb.append(curr);
                }
            }
        }

        return sb.toString();
    }
}