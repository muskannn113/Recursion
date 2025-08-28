public class recursion1 {
    static void show(int n){
        //base case
        if(n==0){
            return; //it goes for backtracking after this (empty the stack)
        }
        System.out.println("Muskan"+n); //pre logic
        show(n-1); //(n-1) RR
        //Post logic -Backtracking
        System.out.println("Garg"+n);
    } //This is tail recursion & its the fastest recursion.

    public static void main(String[] args){
        show(5);
    }
}