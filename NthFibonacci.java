class NthFibonacci {
    static int nthFibonacci(int n) {
        // code here
        if(n==0 || n==1){
            return n;
        }
        int prev=nthFibonacci(n-1);
        int next=nthFibonacci(n-2);
        int fib=prev+next;
        return fib;
    }
}
