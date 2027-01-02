import java.util.*;

class recursiveBubbleSort {
    public static void bubbleSort(int arr[], int n) {

        // Base case
        if (n <= 1) {
            return;
        }

        // Move largest element to the end
        for (int i = 0; i < n - 1; i++) {

            if (arr[i] > arr[i + 1]) {

                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }

        // Recursive call
        bubbleSort(arr, n - 1);
    }

    public static void main(String[] args) {

        int arr[] = { 5, 3, 4, 1, 2 };

        bubbleSort(arr, arr.length);

        System.out.println(Arrays.toString(arr));
    }
}
