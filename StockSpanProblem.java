class StockSpanProblem {
    public ArrayList<Integer> calculateSpan(int[] arr) {
        ArrayList<Integer> list=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        
        for(int i=0; i<arr.length; i++){
            while(!st.isEmpty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                list.add(i-st.peek());
            }else{
                list.add(i+1);
            }
            
            st.push(i);
        }
        
        return list;
    }
}
