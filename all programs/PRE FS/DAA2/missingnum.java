package DAA2;
import java.util.*;
class Solution{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int c=0;
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        for(int i=1;i<n+2;i++){
            c=0;
            for(int j=0;j<n;j++){
                if(a[j]==i){
                    c++;
                    break;
                }
            }
            if(c==0){
                System.out.print(i);
                break;
            }
        }
    }
}