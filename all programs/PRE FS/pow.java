import java.util.*;
public class pow {
    static float calpow(int x,int y)
    {
        if(y==0)
        {
            return 1;
        }
        float z=calpow(x,y/2);
        if(y%2==0)
        {
            return z*z;
        }
        else{
            if(y>0)
            {
                return x*z*z;
            }
            else{
                return z*z/x;
            }
        }
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt();
        int y=sc.nextInt();
        System.out.println(calpow(x,y));
    }
}
