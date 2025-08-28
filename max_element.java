public class max_element {
    static int findmax(int arr[],int i){
        if(i==arr.length){
            return Integer.MIN_VALUE;
        }
        int max=findmax(arr, i+1);
        return Math.max(arr[i],max);
    }
    public static void main(String[] args) {
        int arr[]={4,2,9,7,11,23,8};
        System.out.println(findmax(arr,0));
    }
}
