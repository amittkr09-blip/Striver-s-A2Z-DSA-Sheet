// import java.util.*;

class LinearSearch {
    public static int linSearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };
        int key = 30;
        int result = linSearch(arr, key);
        if (result == -1) {
            System.out.println("Element is not found");
        } else {
            System.out.println("Found at index" + " " + result);
        }

    }
}
