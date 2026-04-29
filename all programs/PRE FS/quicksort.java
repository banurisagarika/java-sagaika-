import java.util.Scanner;
class quicksort{
    public static void qs(int[] a,int l,int h){
        if(l<h){
          int j=partition(a,l,h);
          qs(a,l,j);
          qs(a,j+1,h);
        }
    }
    public static int partition(int[] a,int low, int high){
               int i=low;
               int j=high;
               int pivot=a[i];
               while(i<j){
                   i++;
                   while(a[i]<pivot) i++;
                   while(a[j]>pivot) j--;
                   if(i<j){
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                   };
               }
               int temp=a[j];
               a[j]=a[low];
               a[low]=temp;
               return j;
              
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n=sc.nextInt();
        int a[]=new int[n];
        System.out.println("Enter elements of array:");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        qs(a,0,n-1);
        System.out.println("Sorted array:");
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
        sc.close();
    }

}