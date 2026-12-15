class NextGreaterElement {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        ArrayList<Integer> res=new ArrayList<>();
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[arr.length];
        
        for(int i=0; i<ans.length; i++){
            ans[i]=-1;
        }
        ans[arr.length-1]=-1;
        st.push(arr[arr.length-1]);
        for(int i=arr.length-1; i>=0; i--){
            if(!st.isEmpty()){
                if(st.peek() > arr[i]){
                    ans[i]=st.peek();
                    st.push(arr[i]);
                }else{
                    while(!st.isEmpty() && st.peek()<=arr[i]){
                        st.pop();
                    }
                    if(st.isEmpty()){
                        ans[i]=-1;
                        st.push(arr[i]);
                    } else if(st.peek()>arr[i]){
                        ans[i]=st.peek();
                        st.push(arr[i]);
                    }
                }
            }
        }
        for(int i=0; i<ans.length; i++){
            res.add(ans[i]);
        }  
        return res;
    }
}
