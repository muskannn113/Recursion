public class firstocc {
    static int elementocc(int arr[],int i,int target){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==target){
            return i;
        }
        return elementocc(arr, i+1,target);  
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7};
        System.out.println(elementocc(arr,0,8));
    }
}
