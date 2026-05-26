public class quickSort {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 2};
        qSort(arr, 0, arr.length - 1);
        System.out.println("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
    private static void qSort(int [] arr, int l, int h){
        if(l<h){
            int p = partition(arr, l ,h);
            qSort(arr, l, p-1);
            qSort(arr, p+1, h);
        }
    }
    private static int partition (int [] arr, int l, int h){
        int pvt = arr[h];
        int i = l-1;
        for (int j = l; j < h; j++) {
            if(arr[j]<pvt){
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, h);
        return i + 1;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
