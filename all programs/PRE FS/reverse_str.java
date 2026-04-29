import java.util.*;
class reverse_str {
    static void reversestring(char arr[],int l,int r)
    {
        if(l>=r){
            return;
        }
        char t;
    
            t=arr[l];
            arr[l]=arr[r];
            arr[r]=t;

    
         reversestring(arr,l+1,r-1);
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String i=sc.nextLine();
        char[] s=i.toCharArray();
        int l=0;
        int r=s.length-1;
        reversestring(s,l,r);
        System.out.println(new String(s));
        
    }

}

