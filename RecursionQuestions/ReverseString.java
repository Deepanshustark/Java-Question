import java.lang.*;
public class ReverseString {

    public static String reverse(String str ,int end,StringBuilder sb){
    
    if(end<0) return sb.toString();
    char ch=str.charAt(end);
    sb=sb.append(ch);
    return reverse(str,end-1,sb);

    }
    public static void main(String[] args) {
        String str="nama";
        StringBuilder sb = new StringBuilder("");
        System.out.println(reverse(str,str.length()-1,sb));
    }

    
}
