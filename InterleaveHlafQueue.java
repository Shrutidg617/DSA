class InterleaveHlafQueue {
    public void rearrangeQueue(Queue<Integer> q) {
        int[] arr=new int[q.size()];
        int n=q.size();
        int i=0;
        while(!q.isEmpty()){
            arr[i]=q.poll();
            i++;
        }
        
        for(int j=0,k=(n/2); j<(n/2) && k<n; j++,k++){
            q.offer(arr[j]);
            q.offer(arr[k]);
        }
    }
}
