
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> ch = new Stack<>();
        for(int i = 0; i < tokens.length; i++) {

            if(!tokens[i].equals("+") &&!tokens[i].equals("-") &&
               !tokens[i].equals("*") && !tokens[i].equals("/")) {
                int ans = Integer.parseInt(tokens[i]);
                ch.push(ans);
            }
            else {
                int first = ch.pop();
                int second = ch.pop();
                if(tokens[i].equals("+")) {
                    ch.push(second + first);
                }
                else if(tokens[i].equals("-")) {
                    ch.push(second - first);
                }
                else if(tokens[i].equals("*")) {
                    ch.push(second * first);
                }
                else if(tokens[i].equals("/")) {
                    ch.push(second / first);
                }
            }
        }

        return ch.pop();
    }
}
