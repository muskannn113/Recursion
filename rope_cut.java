public class rope_cut {
    static int ropecut(int n,int a, int b, int c){
        if(n==0){
            return 0;
        }
        if(n<0){
            return -1;
        }
        int cut1=ropecut(n-a, a, b, c);
        int cut2=ropecut(n-b, a, b, c);
        int cut3=ropecut(n-c, a, b, c);
        int maxCut= Math.max(cut1,Math.max(cut2,cut3));

        if(maxCut==-1){
            return -1;
        }
        return maxCut+1;
    }
    public static void main(String[] args) {
        System.out.println(ropecut(5, 1, 2, 5));
    }
}
