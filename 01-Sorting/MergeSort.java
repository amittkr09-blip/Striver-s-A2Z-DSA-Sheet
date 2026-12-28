import java.util.Arrays;

public class MergeSort {

    public static void mergeSort(int arr[], int si, int ei) {

        // Base case
        if (si >= ei) {
            return;
        }

        // Find middle index
        int mid = si + (ei - si) / 2;

        // Sort left half
        mergeSort(arr, si, mid);

        // Sort right half
        mergeSort(arr, mid + 1, ei);

        // Merge both sorted halves
        merge(arr, si, mid, ei);
    }

    public static void merge(int arr[], int si, int mid, int ei) {

        int temp[] = new int[ei - si + 1];

        int i = si;       // Left half iterator
        int j = mid + 1;  // Right half iterator
        int k = 0;        // Temporary array iterator

        while (i <= mid && j <= ei) {

            if (arr[i] <= arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }

            k++;
        }

        // Remaining elements of left half
        while (i <= mid) {
            temp[k] = arr[i];
            i++;
            k++;
        }

        // Remaining elements of right half
        while (j <= ei) {
            temp[k] = arr[j];
            j++;
            k++;
        }

        // Copy temporary array into original array
        for (k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }

    public static void main(String[] args) {

        int arr[] = {6, 3, 9, 5, 2, 8};

        mergeSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}