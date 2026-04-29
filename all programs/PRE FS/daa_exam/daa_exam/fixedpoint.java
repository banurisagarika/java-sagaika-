import java.util.*; 
class fixedpoint  
{ 
public int fixedPoint(int[] A)  
{ 
int lft = 0, rt = A.length - 1; 
while (lft < rt)  
{ 
int mid = (lft + rt) / 2; 
if (A[mid] - mid < 0) 
lft = mid + 1; 
else 
rt = mid; 
} 
return A[lft] == lft ? lft : -1; 
} 
public static void main(String args[]) 
{ 
Scanner sc=new Scanner(System.in); 
int n=sc.nextInt(); 
int arr[]=new int[n]; 
for(int i=0;i<n;i++) 
arr[i]=sc.nextInt(); 
Arrays.sort(arr); 
// Printing the array after sorting 
System.out.println("sorted array[]:"+ Arrays.toString(arr)); 
System.out.println(new fixedpoint().fixedPoint(arr)); 
} 
}

// array index and value at that index is same = fixed point