public class array {
    static void traverse(int a[],int index){
        if(index==a.length){
            return;
        }
        System.out.println(a[index]);
        index++;
        traverse(a,index);
    }
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
        traverse(a,0);
    }
}
