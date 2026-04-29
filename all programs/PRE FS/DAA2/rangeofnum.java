package DAA2;
import java.util.*;
class Solution{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int target=sc.nextInt();
        String words[]=s.split("\\,");
        int i;
        int a[]=new int[words.length];
        for(i=0;i<words.length;i++){
            a[i]=Integer.parseInt(words[i].trim());
        }
        int j;
        int temp;
        for(i=0;i<words.length;i++){
            for(j=i+1;j<words.length;j++){
                if(a[i]>a[j]){
                    temp=a[j];
                    a[j]=a[i];
                    a[i]=temp;
                }
            }
        }
    int count=0;
        
    for(i=0;i<words.length;i++){
        if(a[i]==target){
            System.out.print("["+i+",");
            count++;
            break;
        }
    }
    for(i=words.length-1;i>=0;i--){
        if(a[i]==target){
        System.out.print(i+"]");
        break;
        }
    }
    if(count==0){
        System.out.print("[-1,-1]");
    }
}
}