class ReverseFirstK {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        Stack<Integer> st=new Stack<>();
        Queue<Integer> res=new LinkedList<>();
        
        if(k>q.size()){
            return q;
        }
        int i=0;
        while(!q.isEmpty() && i!=k){
            st.push(q.poll());
            i++;
        } 
        while(!st.isEmpty()){
            res.offer(st.pop());
        }
        while(!q.isEmpty()){
            res.offer(q.poll());
        }
        return res;
    }
}
