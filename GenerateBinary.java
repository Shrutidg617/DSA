class GenerateBinary {
    public ArrayList<String> generateBinary(int n) {
        Queue<String> q=new LinkedList<>();
        ArrayList<String> ans=new ArrayList<>();
        q.offer("1");
        for(int i=1; i<=n; i++){
            String curr=q.poll();
            ans.add(curr);
            q.offer(curr+"0");
            q.offer(curr+"1");
        }
        return ans;
    }
}
