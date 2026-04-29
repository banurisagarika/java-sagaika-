import java.util.*;
class happynum1{
    static boolean happynum(int n)
    {
        if(sum(n)==1||sum(n)==7)
        {
            return true;
        }
        if(sum(n)==4){
            return false;
        }
        return happynum(sum(n));
    }
    static int sum(int n)
    {
        int s=0;
        while(n>0)
        {
            int r=n%10;
            s=s+(r*r);
            n=n/10;
        }
        return s;
    }
    public static void main(String[] arga)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(happynum(n))
        {
            System.out.println("happy number");
        }
        else{
            System.out.println("not happy number");
        }
        sc.close();
    }
}
