import java.lang.*;
public class Palindrome {
    public static void stringPalindrome(String str,int start, int last){
        if(start>last){ System.out.println("true"); return;}
        if(str.charAt(start)!=str.charAt(last)) {System.out.println("false"); return;}
        stringPalindrome(str, start+1, last-1);
        
    }

    public static int numberPalindrome(int n,int rev){
        if(n==0) return rev;
       int r =n%10;
        rev=rev*10+r;
        n=n/10;
        return numberPalindrome(n, rev);
    }
    public static void main(String[] args) {
        // String palindrome
        String str="madam";
        stringPalindrome(str, 0, str.length()-1);

        // number Palindrome
        // int n=12345;int rev;
        // rev=n;
        // if(numberPalindrome(n,0)==rev){
        //     System.out.println("number is palindrome");
        // }
        // else{
        //     System.out.println("Number is not palindrome");
        // }
    }
    
}
