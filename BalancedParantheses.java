class BalancedParantheses {
    public boolean isBalanced(String s) {
        // code here
        Stack<Character> st=new Stack<>();
        int i=0;
        while(i!=s.length()){
            if (s.charAt(i)=='('|| s.charAt(i)=='['||s.charAt(i)=='{'){
                st.push(s.charAt(i));
                i++;
            }
            else if(s.charAt(i)==')'|| s.charAt(i)==']'||s.charAt(i)=='}'){
                if(st.isEmpty()){
                    return false;
                }
                if(s.charAt(i)==')' && st.peek()=='('){
                    st.pop();
                    i++;
                }else if(s.charAt(i)==']' && st.peek()=='['){
                    st.pop();
                    i++;
                }else if(s.charAt(i)=='}' && st.peek()=='{'){
                    st.pop();
                    i++;
                }
                else{
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}
