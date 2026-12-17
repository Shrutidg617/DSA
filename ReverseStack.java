class ReverseStack {
    public void reverseStack(Stack<Integer> st) {
        Queue<Integer> q=new ArrayDeque<>();
        while(!st.isEmpty()){
            q.offer(st.pop());
        }
        while(!q.isEmpty()){
            st.push(q.poll());
        }
    }
}
