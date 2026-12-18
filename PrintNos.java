class PrintNos {
    public void printNos(int n) {
        if(n==1){
            System.out.print("1");
            return;
        }
        System.out.print(n+" ");
        printNos(n-1);
    }
}
