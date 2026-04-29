import java.util.*;

public class removeduplicates
{
    public static int meth1(int n,int []a){
        int c=1;
        int c1=a[0];
        for(int i=1;i<n;i++){
            if(c1!=a[i]){
                c++;
                c1=a[i];
            }
        }
        return c;
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int []arr=new int[n1];
        for(int i=0;i<n1;i++){
            arr[i]=sc.nextInt();

        }
        int ans=meth1(n1,arr);
        System.out.println(ans);
        
        
    }
}
