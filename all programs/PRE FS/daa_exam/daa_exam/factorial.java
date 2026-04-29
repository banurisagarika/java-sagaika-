import java.util.*;
import java.math.*;

public class factorial{
    public static BigInteger fact(int n){
        if(n==0 || n==1){
            return BigInteger.ONE;
        }
        return BigInteger.valueOf(n).multiply(fact(n-1));
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();  
        BigInteger result=fact(n1);
        System.out.println(result);
    }
}