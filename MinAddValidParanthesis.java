class MinAddValidParanthesis {
    public int minParentheses(String s) {
        Stack<Character> st=new Stack<>();
        int ct=0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='('){
                st.push(s.charAt(i));
            }
            else if(s.charAt(i)==')'){
                if(st.isEmpty()){
                    ct++;
                }
                else if(st.peek()=='('){
                    st.pop();
                }
            }
        }
        if(!st.isEmpty()){
            while(!st.isEmpty()){
                st.pop();
                ct++;
            }
        }
        return ct;
    }
}
