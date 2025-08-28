//Count even and odd number between 1 and 100
public class oddEven {
        static int[] countEvenOdd(int n){
            //things to be declared only once must be inside the base condition.
            if(n == 0){
                int[] arr = new int[2]; //Create array of size 2 for storing odd and even counts.
                return arr;  //returning array to main function
            }
            int arr[]=countEvenOdd(n-1);
            if(n%2==0){
                arr[0]++;
            }else{
                arr[1]++;
            }

            return arr;
        }
        static void countEvenOdd(int n,int even,int odd){
            //Base condition
            if(n==0){
                System.out.println("Even count: "+even +"Odd count: "+odd);
                return;
            }
            if(n%2==0){
                even++;
            }else{
                odd++;
            }
            countEvenOdd(n-1, even, odd);
        }
    public static void main(String[] args) {
        // countEvenOdd(100, 0, 0);/
        for(int num : countEvenOdd(100)){
            System.out.println(num);
        }
    }
}
