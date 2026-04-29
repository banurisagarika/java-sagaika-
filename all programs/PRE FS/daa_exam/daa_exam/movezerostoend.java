import java.util.*;

public class movezerostoend{
    public static int[] meth1(int n1,int [] ar){
        int cp=0;  
        
        for(int i=0;i<n1;i++){
            if(ar[i]!=0){
                cp++;
            }
            else{
                for(int j=cp;j<n1;j++){
                    if(ar[j]!=0){
                        int temp=ar[cp];
                        ar[cp]=ar[j];
                        ar[j]=temp;
                        cp++;
                        break;
                    }

                }
            }
        }
        return ar; 
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        
        int []ar=new int[n1];
        for(int i=0;i<n1;i++){
            ar[i]=sc.nextInt();
        }
        int [] arr=meth1(n1,ar);
        for(int i=0;i<n1;i++){
            System.out.print(arr[i]+" ");
        }
        
    }
}
