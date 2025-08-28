public class sumArray {
    static int doSum(int arr[],int index){
        if(arr.length==index){
            return 0;
        }
        int sum=doSum(arr,index+1);
        sum+=arr[index];
        return sum;
    }
    public static void main(String[] args) {
        int arr[]={1,2,4};
        int total_sum= doSum(arr,0);
        System.out.println(total_sum);
    }
}
