class StockSpanProblem {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        ArrayList<Integer> res=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[arr.length];
        
        ans[0]=1;
        st.push(0);
        for(int i=1; i<arr.length; i++){
            while(!st.isEmpty() && arr[st.peek()] <= arr[i]){
                    st.pop();
            }
            if(st.isEmpty()){
                ans[i]=i+1;
            }else{
                ans[i]=i-st.peek();
            }
            st.push(i);
        }
        for(int i=0; i<ans.length; i++){
            res.add(ans[i]);
        }
        return res;
    }
}
