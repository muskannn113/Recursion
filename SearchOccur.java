import java.util.Arrays;
public class SearchOccur {
    static int[] helper(int arr[],int index,int val,int count){
        if(arr.length==index){
            int result[]=new int[count];
            return result;
        }
        if(arr[index]==val){
            count++;
        }
        int result[]=helper(arr, index+1, val, count);
        //Backtrack
        if(arr[index]==val){
            result[count-1]=index;
        }
        return result;
    }
    static int[] SearchOccur(int arr[],int index,int val){
        return helper(arr,index,val,0);
    }
    public static void main(String[] args) {
        
        int arr[]={10,20,90,100,10,77,10,66};

        int result[]=SearchOccur(arr, 0, 10);

        System.out.println(Arrays.toString(result));

    }
}
