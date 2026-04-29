import java.util.*;
class Solution
{
    public static void main(String[] args)
    {
        Scanner sc= new Scanner(System.in);
        String s=sc.nextLine();
        String s1[]=s.split("\\,");
        int n=s1.length;
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=Integer.parseInt(s1[i].trim());
        }
        int temp;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
            if(arr[i]>arr[j])
            {
                temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        }
        
        int t=sc.nextInt();
        int f[]=new int[2];
        int c=0;
        for(int i=0;i<n;i++)
        {
            if(arr[i]==t){
                f[0]=i;
                c++;
                break;
            }

        }
        for(int i=n-1;i>0;i--)
        {
            if(arr[i]==t)
            {
                f[1]=i;
                break;
            }

        }
if(c==0)
{
    f[0]=-1;
    f[1]=-1;
}
            System.out.println(Arrays.toString(f));
        
    }
}








// You are part of a team developing a climate monitoring system that records temperature readings 
// from various sensors placed across different regions. 
// The temperature data is recorded every hour and stored in a sorted list, 
// where each entry represents the temperature at a specific time.

// The system occasionally needs to analyze periods of extreme weather, 
// such as heatwaves or cold spells. 
// To do this, it must identify the first and last occurrences of a specific temperature 
// within the recorded data, which helps in understanding the duration of these extreme conditions.

// Your task is to implement a module 
// that finds the first and last positions of a given temperature in the sorted list of temperature readings.

// NOTE:
// If the target temperature is not found in the list, the function should return [-1, -1].
// The solution should be efficient, as the temperature data could be extensive.

// Input Format:
// -------------
// Line-1 : Comma(,) separated list of numbers, represents temperature
// Line-2 : A number, target value

// Output Format:
// --------------
// Line-1 : Comma(,) seperated numbers, represents indexes, check sample output

// Sample input1:
// -------------
// 15, 18, 18, 21, 21, 21, 24, 30
// 21

// Sample output1:
// --------------
// [3, 5]

// Sample input2:
// -------------
// 10, 20, 30, 40, 50, 60, 70, 80
// 60

// Sample output2:
// --------------
// [5, 5]
