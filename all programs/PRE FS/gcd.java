import java.util.*;
class gcd{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        Arrays.sort(nums);
        int first=nums[0];
        int second=nums[n-1];
        int result=gcd1(first,second);
        System.out.println(result);
        sc.close();
    }
    static int gcd1(int n,int m){
        if(m==0) return n;
        return gcd1(m,n%m);
    }
}
