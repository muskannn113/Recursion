public class powerx {
    static int powerofx(int x,int n){
        if(n==0) return 1;
        return x*powerofx(x, n-1);
    }
    public static void main(String[] args) {
        System.out.println(powerofx(2,3));
    }
}
