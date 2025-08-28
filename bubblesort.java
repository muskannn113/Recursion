public class bubblesort {
    static void sortBubble(int arr[],int n){
        //base case
        if(n==1){
            return;
        }
        for(int i=0;i<n-1;i++){
            if(arr[i]>arr[i+1]){
                int temp=arr[i];
                arr[i]=arr[i+1];
                arr[i+1]=temp;
            }
        }
        sortBubble(arr, n-1);
    }
    public static void main(String[] args) {
        int arr[]={5,1,3,2,4};
        sortBubble(arr,arr.length);
        System.out.print("Sorted array: ");
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
