class ReverseFirstKEle {
    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        Stack<Integer> st=new Stack<>();
        if(k>q.size()){
            return q;
        }
        int[] arr=new int[q.size()-k];    
        int i=0;
        while(!q.isEmpty() && i!=k){
            st.push(q.poll());
            i++;
        }
        while(!st.isEmpty()){
            q.offer(st.pop());
        }
        i=0;
        while(i!=q.size()-k){
            q.offer(q.poll());
            i++;
        }    
        return q;
    }
}
