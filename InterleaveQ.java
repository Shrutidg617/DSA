class InterleaveQ {
    public void rearrangeQueue(Queue<Integer> q) {
        Queue<Integer> q1=new LinkedList<>();
        Queue<Integer> q2=new LinkedList<>();
        int n=q.size();
        
        int i=0;
        
        while(!q.isEmpty() && i!=(n/2)){
            q1.offer(q.poll());
            i++;
        }
        while(!q.isEmpty() && i!=n){
            q2.offer(q.poll());
        }
        
        while(!q1.isEmpty() || !q2.isEmpty()){
            q.offer(q1.poll());
            q.offer(q2.poll());
        }
    }
}
