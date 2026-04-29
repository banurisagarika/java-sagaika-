import java.util.*;
class PrimeSetBits{
    public static int psb(int n1,int n2){
        int primm=0;
        for(int i=n1;i<=n2;i++){
            int n=i;
            int c=0;
            while(n>0){
                c+=(n&1);
                n=n>>1;
            }
            if(isprime(c)) primm++;
        }
        return primm;
    }
    public static boolean isprime(int n){
        int c2=0;
        int num=n;
        for(int i=1;i<=num;i++){
            if(num%i == 0){
                c2++;
            }
       }
        if(c2==2) return true;
        return false;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        System.out.println(psb(n1,n2));
        sc.close();
    }
}