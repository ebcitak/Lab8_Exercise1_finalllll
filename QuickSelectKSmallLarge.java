import java.util.Scanner;

public class QuickSelectKSmallLarge {

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static int quickSelect(int[] arr, int low, int high, int targetIndex) {
        while (low <= high) {
            int pivotIndex = partition(arr, low, high);

            if (pivotIndex == targetIndex) {
                return arr[pivotIndex];
            } else if (targetIndex < pivotIndex) {
                high = pivotIndex - 1;
            } else {
                low = pivotIndex + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = input.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter k: ");
        int k = input.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid value of k!");
        } else {
            int smallestIndex = k - 1;
            int largestIndex = n - k;

            int[] smallestArray = arr.clone();
            int[] largestArray = arr.clone();

            int kthSmallest = quickSelect(smallestArray, 0, n - 1, smallestIndex);
            int kthLargest = quickSelect(largestArray, 0, n - 1, largestIndex);

            System.out.println("\n--- Results ---");
            System.out.println(k + "th smallest element: " + kthSmallest);
            System.out.println(k + "th largest element: " + kthLargest);
        }

        input.close();
    }
}