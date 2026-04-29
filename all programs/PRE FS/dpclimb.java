/*Sharath is playing a game where he has to cross N levels to win. 

The rules of the game allow Sharath to take one of the following steps:
    -Jump 1 level in one step.
    -Jump 2 levels in one step.
    
Your task is to determine the number of distinct ways Sharath can reach the Nth level.

Constraints:

    1 <= N <= 45

Input Format:
-------------
Line-1: An Integer N represents number of levels.
  
Output Format:
--------------
Print an integer.


Sample Input-1:
---------------
2
  
Sample Output-1:
----------------
2

Explanation:
------------
1. 1-level+ 1-level =2
2. 2 levels in one step.
   
Sample Input-2:
---------------
4
  
Sample Output-2:
----------------
5

Explanation:
------------
1. 1-level + 1-level + 1-level + 1-level = 4
2. 1-level + 1-level + 2-levels = 4
3. 1-level + 2-levels + 1-level = 4
4. 2-levels + 1-level + 1-level = 4
5. 2-levels + 2-levels  = 4*/


import java.util.*;
class ClimbingStairs{
    public static int d1(int n)
    {
        int dp[]=new int[n+1];
        
        if(n<=2){
            return n;
        }
        dp[0]=0;
        dp[1]=1;
        dp[2]=2;
        for(int i=3;i<=n;i++)
        {
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
        
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(d1(n));
    }
}



/*memorization


import java.util.*;
class ClimbingStairs{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int res=climb(n);
        System.out.print(res);
        
    }
    public static int climb(int n){
        HashMap<Integer,Integer> ans=new HashMap();
        ans.put(0,0);
        ans.put(1,1);
        ans.put(2,2);
        return dpm(n,ans);
    }
    public static int dpm(int n,HashMap<Integer,Integer> ans){
        // if(n<=2) return n;
        if(ans.containsKey(n)){
            return ans.get(n);
        }
        int stairs=dpm(n-1,ans)+dpm(n-2,ans);
        ans.put(n,stairs);
        return stairs;
    }
    
    
}

*/