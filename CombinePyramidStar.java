import java.util.*;

public class CombinePyramidStar{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n = sc.nextInt();
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i-1; j++) {
                System.out.print(" ");
            }
            for (int k = i; k <=2*n-i; k++) {
                System.out.print("*");
            } 
            System.out.print("\n");
        }
        for (int s = 1; s <=n; s++) {
            if(s==1)
            continue;
            for (int l = 1; l <=n-s; l++) {
                System.out.print(" ");
            }
            for (int m = 1; m<=2*s-1; m++) {
                System.out.print("*");
            } 
            System.out.print("\n");
        }
    }    
}