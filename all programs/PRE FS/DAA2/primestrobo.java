package DAA2;

import java.util.*;
class Solution{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String n=sc.next();
        int m=n.length();
        List<String> s=Strobogram(m);
        Collections.sort(s);
        if(s.contains(n)){
            System.out.print("true ");
        }
        else{
            System.out.print("false ");
        }
        if(isprime(Integer.parseInt(n)) && s.contains(n)){
            System.out.println("true");
        }
                else{
            System.out.print("false ");
                }
    }
    public static boolean isprime(int n){
        int c=0;
        for(int i=1;i<n;i++){
            if(n%i==0){
                c++;
            }
            if(c>1){
                break;
            }
        }
        if(c==1){
            return true;
        }
        else{
            return false;
        }
    }
    static char[][] digitpair={{'1','1'},{'8','8'},{'6','9'},{'9','6'}};
    public static List<String> Strobogram(int n){
        return helper(n,n);
    }
    public static List<String> helper(int n,int k){
        if(n==0) return new ArrayList<String>(Arrays.asList(""));
        if(n==1) return new ArrayList<String>(Arrays.asList("0","1","8"));
        List<String> sublist=helper(n-2,k);
        List<String> result=new ArrayList<String>();
        for(String str:sublist){
         if(n!=k){
            result.add("0"+str+"0");
         }
         for(char[] adigit:digitpair){
            result.add(adigit[0]+str+adigit[1]);
         }
        }
    return result;
        
    }
    
}