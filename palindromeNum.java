public class palindromeNum {
    static boolean isPalindrome(int num,int org, int reverse){
        //base case
        if(num==0){
            return org==reverse;
        }
        int digit=num%10;
        reverse=reverse*10+digit;
        return isPalindrome(num/10, org, reverse); //RR is num/10
        
    }
    //think about scope before using any variable.
    //static int rev;
    static int palindrome(int num){
        return palindrome(num,0);
    }
    //Helper function
    static int palindrome(int num,int rev){
        //Base case
        if(num==0){
            return rev;
        }
        return palindrome(num/10,rev*10+num%10);
    }
    public static void main(String[] args){
        boolean result= isPalindrome(151,151,0);
        System.out.println(result? "palindrome":"not");
    }
}
