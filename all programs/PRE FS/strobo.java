// import java.util.*;
// public class strobo {
//     public static List<String> helper(int n,int m){
//         if(n==0) return new ArrayList<String>(Arrays.asList(""));
//         if(n==1) return new ArrayList<String>(Arrays.asList("0","1","8"));
//         List<String> sublist=helper(n-2,m);
//         List<String> result=new ArrayList<String>();
//         for(String str:sublist){
//             if(n!=m){
//                 result.add("0"+str+"0");
//             }
//             for(char[] digit:digitpair){
//                 result.add(digit[0]+str+digit[1]);
//             }
//         }
//         return result;
//     }
//     public static List<String> findstrobogram(int n){
//         return helper(n,n);

//      static char [][] digitpair={{'1','1'},{'8','8'},{'6','9'},{'9','6'}};
// 	public static void main(String[] args) {
// 	    Scanner sc=new Scanner(System.in);
// 	    int n=sc.nextInt();
// 	    List<String> ans=findstrobogram(n);
// 	    Collections.sort(ans);
// 	    System.out.println(ans);
// 	}
	
//    }
   
// }







import java.util.*;
class strobo{
    static char[][] digitpair={{'1','1'},{'8','8'},{'6','9'},{'9','6'}};
    static List<String> helper(int n,int m)
    {
        if(n==0) return new ArrayList<String>(Arrays.asList(""));
        if(n==1){
            return new ArrayList<String>(Arrays.asList("0", "1", "8"));
        }
        List<String> sub= helper(n-2,m);
        List<String> res=new ArrayList<String>();
        for(String str:sub){
        if(n!=m){
            res.add("0"+str+"0");
        }
        for(char[] digit:digitpair){
            res.add(digit[0]+str+digit[1]);}
        }
        return res; 
    }

    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();;
        List<String> r=helper(n,n);
        Collections.sort(r);
        System.out.println(r);
        sc.close();
    }
}






