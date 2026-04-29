import java.util.*;
import java.math.BigInteger;
class Solution
{
    static BigInteger fac(int n)
    {
        if(n<=0)
        {
            return BigInteger.ONE;
        }
        return BigInteger.valueOf(n).multiply(fac(n-1));
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(fac(n));
    }
}