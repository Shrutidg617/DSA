class reverseFirstKQ {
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
        i=0;  
        while(!q.isEmpty()){
            arr[i]=q.poll();
            i++;
        }  
        while(!st.isEmpty()){
            q.offer(st.pop());
        }
        for(i=0; i<arr.length; i++){
            q.offer(arr[i]);
        }
        return q;
    }
}
