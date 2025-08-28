public class fibonnaciN {
    static int fib(int n){
        if(n==0){return 0;}
        if(n==1){ return 1;}
        return fib(n-1)+fib(n-2);
    }

    public static void main(String[] args) {
        System.out.println("5th fibonnaci number is : "+fib(5));
    }
}
