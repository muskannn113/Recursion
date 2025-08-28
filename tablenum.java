public class tablenum {
    static void tableofnum(int num,int i){
        //Base Case
        if(i==0){
            return;
        }
        tableofnum(num, i-1);
        //Backtracking
        System.out.println(num +"x"+i+"="+(num*i));
    }
    static String printtable(int num,int i){
        if(i==11){
            return "";
        }
        String r1=printtable(num, i+1);
        return  num+"*"+i+"="+(num*i)+"\n"+r1;
    }
    public static void main(String[] args) {
        //tableofnum(3,10);
        String r=printtable(2, 1);
        System.out.println(r);
    }
}
