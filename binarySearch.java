import java.util.Scanner;

public class binarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the target element to search: ");
        int target = sc.nextInt();
        int result = search(arr, target);
        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found in the array.");
        }
    }

    private static int search (int [] arr ,  int target){
        int l = 0;
        int r = arr.length-1;
        while (l<=r){
            int m = l +(r-l)/2;
            if(arr[m] == target){
                return m;
            }
            else if(arr[m]<target){
                l = m+1;
            }else{
                r=m-1;
            }
        }
        return -1;
    }
}
