package DAA2;

import java.util.*;
class Solution{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String []s=new String[n];
        for(int i=0;i<n;i++){
            s[i]=sc.next();
        }
        Map<String,Integer> h=new hashMap<>();
        String ls=smallestLen(s);
        StringBuilder k=new StringBuilder();
        for(int i=0;i<ls.length();i++){
            h.add(ls[i],h.getOrDefault(ls[i],0)+1);
        }
        
    }
    public static String smallestLen(String[] s){
        String j=s[0];
        int l=s[0].length();
        for(int i=1;i<s.length();i++){
            int t=s[i].length();
            if(t<l){
                l=t;
                j=s[i];
            }
        }
        return j;
    }
}





