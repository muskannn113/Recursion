public class max_array{
    static int max(int arr[],int index){
        if(arr.length==index){
            return Integer.MIN_VALUE;
        }
        int m =max(arr,index+1);
        if(arr[index]>m){
            m=arr[index];
        }
        return m;
    }
    static int min(int arr1[],int index){
        if(arr1.length==index){
            return Integer.MAX_VALUE;
        }
        int m=min(arr1,index+1);
        if(arr1[index]<m){
            m=arr1[index];
        }
        return m;
    }
    public static void main(String[] args) {
        int arr[]={90,100,8,50,88,66};
        int r= max(arr,0);
        System.out.println("Max is " +r);

        int arr1[]={1,2,3,10,0};
        int r1=min(arr1,0);
        System.out.println("Min is : "+r1);
    }
}