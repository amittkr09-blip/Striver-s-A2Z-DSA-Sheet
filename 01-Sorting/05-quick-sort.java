import java.util.Arrays;

class quickSort {

    public static void quickSort(int arr[], int si, int ei) {

        // Base case
        if (si >= ei) {
            return;
        }

        // Pivot index
        int pIdx = partition(arr, si, ei);

        quickSort(arr, si, pIdx - 1); // Left
        quickSort(arr, pIdx + 1, ei); // Right
    }

    public static int partition(int arr[], int si, int ei) {

        int pivot = arr[ei];
        int i = si - 1;

        for (int j = si; j < ei; j++) {

            if (arr[j] <= pivot) {

                i++;

                // Swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        // Place pivot at correct position
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i;
    }

    public static void main(String[] args) {

        int arr[] = {6, 3, 9, 8, 2, 5};

        quickSort(arr, 0, arr.length - 1);

        System.out.println(Arrays.toString(arr));
    }
}