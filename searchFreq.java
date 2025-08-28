public class searchFreq {
    static int elementfreq(int arr[],int index,int val){
        if(arr.length==index){
            return 0;
        }
        int count=elementfreq(arr, index+1, val);
        if(arr[index]==val){
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        int arr[]={11,22,3,88,55,88,90,88};
        int value=88;
        System.out.println(elementfreq(arr,0,value));

    }
}
