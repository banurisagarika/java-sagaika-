import java.util.*;

public class rotatearray{ 

    static Integer[] rotate(Integer[] arr,int n1,int nr){ 
        nr=nr%n1;
        List<Integer> l1=Arrays.asList(arr);
        Collections.reverse(l1);
        Collections.reverse(l1.subList(0,nr));
        Collections.reverse(l1.subList(nr,n1)); 
        Integer []arr1=l1.toArray(new Integer[0]);
        return arr1;

    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        Integer arr[]=new Integer[n1];
        for(int i=0;i<n1;i++){
            arr[i]=sc.nextInt();
        }
        int nr=sc.nextInt();
        Integer [] arr2=rotate(arr,n1,nr);  
        for(int i=0;i<arr2.length;i++){
            System.out.print(arr2[i]+" ");
        }
    }
}

