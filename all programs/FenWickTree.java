import java.util.*;
class FenWickTree {
    int arr[];
    int bit[];
    int n;
    public FenWickTree(int[] arr){
        this.n=arr.length;
        this.arr=arr;
        this.bit=new int[n + 1];
        for (int i=0;i<n;i++){
            init(i,arr[i]);
        }
    }
    public void init(int i,int val){
        i++;
        while (i<=n) {
           bit[i]+=val;
           i+=(i & -i);
        }
    }
    public void update(int in,int val) {
        int dif=val - arr[in];
        arr[in]=val;
        init(in,dif);
    }
    public int sumrange(int n1,int n2) {
        return getsum(n2)-getsum(n1-1);
    }
    public int getsum(int n) {
        n++;
        int s=0;
        while(n>0){
            s+=bit[n];
            n-=(n & -n);
        }
        return s;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int q=sc.nextInt();
        int arr[]=new int[n];
        for (int i=0; i<n;i++){
            arr[i]=sc.nextInt();
        }
        FenWickTree fent=new FenWickTree(arr);
        while (q-->0){
            int qu=sc.nextInt();
            if (qu == 1){
                int n1=sc.nextInt();
                int n2=sc.nextInt();
                System.out.println(fent.sumrange(n1,n2));
            }
            else{
                int in=sc.nextInt();
                int val=sc.nextInt();
                fent.update(in,val);
            }
        }
    }
}