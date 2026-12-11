import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    public static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] leftArr = new int[n1];
        int[] rightArr = new int[n2];

        for (int i = 0; i < n1; i++) {
            leftArr[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArr[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            if (leftArr[i] <= rightArr[j]) {
                arr[k] = leftArr[i];
                i++;
            } else {
                arr[k] = rightArr[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = leftArr[i];
            i++;
            k++;
        }
        while (j < n2) {
            arr[k] = rightArr[j];
            j++;
            k++;
        }
    }

    public static int[] findMinDifference(int[] arr, int m) {
        int n = arr.length;
        if (m <= 0 || m > n) {
            return null;
        }

        mergeSort(arr, 0, n - 1);

        int minDifference = Integer.MAX_VALUE;
        int startIndex = 0;

        for (int i = 0; i <= n - m; i++) {
            int diff = arr[i + m - 1] - arr[i];
            if (diff < minDifference) {
                minDifference = diff;
                startIndex = i;
            }
        }

        int[] selectedPackets = new int[m];
        for (int i = 0; i < m; i++) {
            selectedPackets[i] = arr[startIndex + i];
        }

        return selectedPackets;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();

        int[] packets = new int[n];
        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            packets[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[] selected = findMinDifference(packets, m);

        if (selected == null) {
            System.out.println("Invalid number of students!");
        } else {
            int minDiff = selected[m - 1] - selected[0];
            System.out.println("Selected packets: " + Arrays.toString(selected));
            System.out.println("Minimum difference: " + minDiff);
        }

        input.close();
    }
}

/*
QUESTIONS:

Operation                    | Time Complexity
Merge Sort                   | O(n log n)
Examining consecutive groups | O(n)

- Why is Merge Sort O(n log n)?
  Merge Sort uses a divide-and-conquer approach. The array is repeatedly divided
  in half, creating log2(n) levels. At each level, merging all subarrays takes
  O(n) time in total. Combining both gives O(n log n).

- Why is examining the groups O(n)?
  The loop checks every consecutive group of size m from index 0 to n - m,
  running (n - m + 1) times. Each iteration performs O(1) subtraction and
  comparison, resulting in O(n) time complexity.
*/