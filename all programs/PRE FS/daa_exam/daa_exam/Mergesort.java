import java.util.Scanner;
import java.util.*;

public class Mergesort {
  public static void main(String a[]) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter array size");
    int n = sc.nextInt();

    int[] list = new int[n];
    System.out.println("Enter numbers ");

    for (int i = 0; i < n; i++) {
      int number = sc.nextInt();
      list[i] = number;
    }
    System.out.println("List before  sorting: " + Arrays.toString(list));
    mergeSort(list, 0, list.length - 1);
    System.out.println("List after  sorting: " + Arrays.toString(list));
  }

  public static void mergeSort(int list[], int low, int high) {
    if (low >= high)
      return;

    int middle = (low + high) / 2;
    mergeSort(list, low, middle);
    mergeSort(list, middle + 1, high);
    merge(list, low, middle, high);
  }

  /* Function to merge the two halfs arr[l..m] and arr[m+1..r] of array arr[] */
  static void merge(int arr[], int l, int m, int r) {
    int i, j, k;
    int left = m - l + 1;
    int right = r - m;

    /* create temp arrays */
    int L[] = new int[left];
    int R[] = new int[right];
    /* Copy data to temp arrays L[] and R[] */
    for (i = 0; i < left; i++)
      L[i] = arr[l + i];
    for (j = 0; j < right; j++)
      R[j] = arr[m + 1 + j];

    /* Merge the temp arrays back into arr[l..r] */
    i = 0;
    j = 0;
    k = l;
    while (i < left && j < right) {
      if (L[i] <= R[j]) {
        arr[k] = L[i];
        i++;
      } else {
        arr[k] = R[j];
        j++;
      }
      k++;
    }

    /* Copy the remaining elements of L[], if there are any */
    while (i < left) {
      arr[k] = L[i];
      i++;
      k++;
    }

    /* Copy the remaining elements of R[], if there are any */
    while (j < right) {
      arr[k] = R[j];
      j++;
      k++;
    }

  }
}