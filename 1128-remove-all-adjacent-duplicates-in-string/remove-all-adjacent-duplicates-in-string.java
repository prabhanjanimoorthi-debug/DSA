class Solution {
    public String removeDuplicates(String s) {
        char [] s1=s.toCharArray();
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(!stack.isEmpty()&&stack.peek()==s1[i])
            {
                stack.pop();
            }
            else
            stack.push(s1[i]);
        }
        String ans="";
        while(!stack.isEmpty())
        {
           ans=stack.pop()+ans;
        }
        return ans;
    }
}