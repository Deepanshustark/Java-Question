public class MaximumElementArray {
    public static int max(int arr[],int si,int len,int largest){
    
    if(si>len) return largest;
    if(arr[si]>largest) largest=arr[si];
    return max(arr,si+1,len,largest);


    }
    public static void main(String[] args) {
        int arr[]={54,86,89,67,69};
        int len=arr.length;
        int largest=arr[0];
        System.out.println(max(arr,0,len-1,largest));
    }
    
}
