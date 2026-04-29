import java.util.*;
public class missingnumbers{
    public static int meth1(int n,int[]a){  
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum+=a[i];
        }
        int t1=n+1;
        int t=(t1*(t1+1))/2;
        return t-sum;
        
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
       
        int []a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
            
            
        }
        int ans=meth1(n,a);
        System.out.println(ans);
        
    }
}
