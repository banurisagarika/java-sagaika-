// import java.util.*;
// class valid{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String s1=sc.next();
//         String s2=sc.next();
//         System.out.print(func(s1,s2));
//         sc.close();
//     }
//     static int func(String s1,String s2){
//         int n1=s1.length();
//         int n2=s2.length();
//         int left=0;
//         int right=0;
//         while(right<n2){
//             if(s1.charAt(left)==s2.charAt(right)){
//                 left++;
//                 right++;
//             }
//             else if(Character.isDigit(s2.charAt(right))){
//                 StringBuilder res=new StringBuilder();
//                 res.append(s2.charAt(right));
//                 right++;
//                 while(right<n2){
//                     if(Character.isDigit(s2.charAt(right))){
//                         res.append(s2.charAt(right));
//                         right++;
//                     }
//                     else{
//                         break;
//                     }
//                 }
            
//            boolean tf= compare(n1,res.toString(),left,right);
//            if(tf){
//                left=left+Integer.parseInt(res.toString());
//                right++;
//            }
//         }}
//         return left == n1 && right == n2 ? 1 : 0;
//     }
//     static boolean compare(int n1,String res,int left,int right){
//         int ch=Integer.parseInt(res);
//         if((left+ch)<n1){
//             return false;
//         }
//         else{
//             return true;
//         }
//     }
// }

// import java.util.*;
// class ValidWordAbbreviation{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         String s1=sc.next();
//         String s2=sc.next();
//         System.out.print(func(s1,s2));
//     }
//     static boolean func(String s1,String s2){
//         int n1=s1.length();
//         int n2=s2.length();
//         int left=0;
//         int right=0;
//         while(right<n2){
//             if(left < n1 && s1.charAt(left) == s2.charAt(right)){
//                 left++;
//                 right++;
//             }
//             else if(Character.isDigit(s2.charAt(right))){
//                 StringBuilder res=new StringBuilder();
//                 res.append(s2.charAt(right));
//                 right++;
//                 while(right<n2){
//                     if(Character.isDigit(s2.charAt(right))){
//                         res.append(s2.charAt(right));
//                         right++;
//                     }
//                     else{
//                         break;
//                     }
//                 }
//           boolean tf= compare(n1,res.toString(),left,right);
//           if(tf){
//               left=left+Integer.parseInt(res.toString());
//               right++;
//           }
//         }}
//          if ((left + ch) > n1{
//                 return false;
//                 }
            
//         return left == n1 && right == n2 ? 1 : 0;
//     }
//     static boolean compare(int n1,String res,int left,int right){
//         int ch=Integer.parseInt(res);
//         if((left+ch)<n1){
//             return false;
//         }
//         else{
//             return true;
//         }
//     }
// }


import java.util.*;

class ValidWordAbbreviation 

{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        System.out.print(func(s1, s2));
        sc.close();
    }

    static boolean func(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        int left = 0, right = 0;
        while (right < n2) {
        if (left < n1 && s1.charAt(left) == s2.charAt(right)) {
                left++;
                right++;
            } 
            else if (Character.isDigit(s2.charAt(right))) {
                if (s2.charAt(right) == '0') {
                    return false; 
                }

            StringBuilder res = new StringBuilder();
            while (right < n2 && Character.isDigit(s2.charAt(right))) {
                    res.append(s2.charAt(right));
                    right++;
                }

                int num = Integer.parseInt(res.toString());
                if (left + num > n1) {
                    return false;
                }
                left += num;
            } 
                else {
                return false; 
                }
        }
        return left == n1;
    }
}

