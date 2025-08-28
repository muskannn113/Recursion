public class lastocc {
    static int lastIndex(int arr[], int idx, int target) {
        if (idx == arr.length)
            return -1;

        int foundIndex = lastIndex(arr, idx + 1, target);  //This stores -1 in foundIndex when base condition gets satisfied.

        /* We are checking found index to be -1 because at the point where arr[idx] becomes == target, the foundindex value is replaced by i 
           and it will no longer go inside if block .This fixes the found index value at the first occ of that element from right 
           to left in the array, and returns foundindex at the end of backtracking to the main function.*/

        if (foundIndex == -1 && arr[idx] == target) {
            return idx;
        }

        return foundIndex;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 4, 8, 9 };
        lastIndex(arr, 0, 4);
    }
}
