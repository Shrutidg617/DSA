class NextGreaterElement {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        ArrayList<Integer> res=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        
        for(int i=0; i<arr.length; i++){
            res.add(-1);
        }
       
        for(int i=arr.length-1; i>=0; i--){
            while(!st.isEmpty() && st.peek()<=arr[i]){
                st.pop();
            }
            if(!st.isEmpty()){
                res.set(i,st.peek());
            }
            st.push(arr[i]);
        }
        
        return res;
    }
}
