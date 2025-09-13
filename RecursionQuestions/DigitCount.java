public class DigitCount {
    public static int count(int n, int num){
        if(n==0) return num;
        num++;
        n=n/10;
        return count(n,num);
    }
    public static void main(String[] args) {
        int num=0;
        System.out.println(count(123456,num));
    }
    
}
