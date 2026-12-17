class ReverseQueue {
    public void reverseQueue(Queue<Integer> q) {    
        int[] arr=new int[q.size()];
        int i=0;
        while(!q.isEmpty()){
            arr[i]=q.poll();
            i++;
        }
        for(i=arr.length-1; i>=0; i--){
            q.offer(arr[i]);
        }
    }
}
