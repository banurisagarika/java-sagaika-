/*
Implement a function calculate_total_balance that accepts a list of N transaction 
amounts and the number of threads as input. The function should divide the 
transactions equally among the specified number of threads, where each thread 
processes its assigned transactions and computes the partial balance. 

The function should then aggregate the partial balances from all threads and 
return the total balance. Ensure proper synchronization to prevent data 
inconsistencies.

Sample Input:
-------------
10          // N transactions
150 -50 200 -100 250 -75 300 -125 400 -200      // amounts[]
3           //threads

Sample Output:
--------------
750


*/
import java.util.*;
class day19-2{
    static int calculate_total_balance(int arr[],int t)
    {
        maxe=t;
        int balancesa[]=new int[t];
        List<ArrayList> subarr=new List<ArrayList>();
        int j=0;
        for(int i=0;i<t;i++)
        {
            int temp[]=subarr.get(i);
            //i want to add j(0) to j+3(t) elements of main array in this temp array and calculate its balanace then add to balancesa array then increment j=j+3 then 
            //it goes to 3 t0 6 then at last it should even take the remaining elements.
        }

    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int t=sc.nextInt();
        calculate_total_balance(arr,t);
    }
}
