public class SumOfDigit {

    public static int sumOfDigit(int n,int sum){
        if(n==0) return sum;
        int last=n%10;
        sum=sum+last;
        n=n/10;
       return  sumOfDigit(n,sum);
    }
    public static void main(String[] args) {
        int n=12345,sum=0;
        System.out.println(sumOfDigit(n,sum));
    }
    
}
