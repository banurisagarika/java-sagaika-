import java.util.*;
class climbing{
 static int Climbling(int n){
         if(n<=2){
             return n;
         }
         else{
              return (Climbling(n-1)+Climbling(n-2));
         }
 }

	public static void main(String[] args) {
	       Scanner sc=new Scanner(System.in);
	       int m=sc.nextInt();
	       int result=Climbling(m);
	       System.out.print(result+" ");
	}
}
