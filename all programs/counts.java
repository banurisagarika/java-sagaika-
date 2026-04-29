import java.util.*;
class counts{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.print(func(n));
        sc.close();
    }
    // static List<Integer> func(int n){
    //     ArrayList<Integer> arr=new ArrayList<>();
    //     for(int i=0;i<=n;i++){
    //         arr.add(bits(i));
    //     }
    //     return arr;
    // }
    static int func(int ele){
        int c=0;
        while(ele>0){
            if((ele&1)==1){
                c++;
            }
            ele=ele>>1;
        }
        System.out.println(c);
        return c;
    }
} 