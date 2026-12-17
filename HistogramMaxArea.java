class HistogramMaxArea {
    public static int[] helper1(int[] arr){
        //for nse
        int nse[]=new int[arr.length];
        Stack<Integer> st=new Stack<>();
        for(int i=arr.length-1; i>=0; i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                nse[i]=arr.length;
            }else{
                nse[i]=st.peek();
            }
            st.push(i);
        }
        return nse;
    }
    public static int[] helper2(int[] arr){
        //for pse
        int pse[]=new int[arr.length];
        Stack<Integer> st=new Stack<>();
        for(int i=0; i<arr.length; i++){
            while(!st.isEmpty() && arr[st.peek()] >=arr[i]){
                st.pop();
            }
            if(st.isEmpty()){
                pse[i]=-1;
            }else{
                pse[i]=st.peek();
            }
            st.push(i);
        }
        return pse;
    }
    public static int getMaxArea(int arr[]) { //O(3n)~=O(n)
        int maxArea=0;
        int[] nse=helper1(arr); //O(n)
        int[] pse=helper2(arr);//O(n)
        for(int i=0; i<arr.length; i++){//O(n)
            int nseIdx=nse[i];
            int pseIdx=pse[i];
            int width=nseIdx-pseIdx-1;
            int currArea=arr[i]*width;
            maxArea=Math.max(maxArea,currArea);
        }
        return maxArea;
    }
}
