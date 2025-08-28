public class factorial {
    static int fact(int num){
        if(num==1||num==0){
            return 1;
        }
        return num*fact(num-1);
    }
    static void fact(int num,int result){
        if(num==1){
            System.out.println("Factorial is "+result);
            return;
        }
        fact(num-1,result*num);
    }
    public static void main(String[] args) {
        fact(5,1);
        System.out.println(fact(5));
    }
}
