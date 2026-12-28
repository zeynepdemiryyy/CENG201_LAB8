/*
 * Name: SAFİYE ZEYNEP DEMİRYÜLEK    
 * Student ID: 240440010
 * Date: 12/12/2026
 */

import java.util.Arrays;
import java.util.Scanner;

public class ChocolateDistribution {

    // Merge Sort: Divide the array into smaller parts.
    public static void mergeSort(int[] arr, int left, int right) {
        if (arr == null || left >= right) {
            return;
        }

        // Find the middle index.
        int mid = left + (right - left) / 2;

        // Sort the left half.
        mergeSort(arr, left, mid);

        // Sort the right half.
        mergeSort(arr, mid + 1, right);

        // Merge the sorted halves.
        merge(arr, left, mid, right);
    }

    // Merge two sorted subarrays.
    public static void merge(int[] arr, int left, int mid, int right) {
        int[] tempArray = new int[arr.length]; // temporary array for merging
        int first1 = left;      // beginning of left subarray
        int last1 = mid;        // end of left subarray

        int first2 = mid + 1;   // beginning of right subarray
        int last2 = right;      // end of right subarray

        int index = first1;     // next available location in tempArray

        // Compare elements from both subarrays.
        for (index = first1; (first1 <= last1) && (first2 <= last2); ++index) {
            if (arr[first1] < arr[first2]) {
                tempArray[index] = arr[first1];
                ++first1;
            } else {
                tempArray[index] = arr[first2];
                ++first2;
            }
        }

        // Finish the first subarray, if there are elements left.
        for (; first1 <= last1; ++first1, ++index) {
            tempArray[index] = arr[first1];
        }

        // Finish the second subarray, if there are elements left.
        for (; first2 <= last2; ++first2, ++index) {
            tempArray[index] = arr[first2];
        }

        // Copy the merged elements back into the original array.
        for (index = left; index <= right; ++index) {
            arr[index] = tempArray[index];
        }
    }

    // Find the minimum difference for chocolate distribution.
    public static int[] findMinDifference(int[] arr, int m) {
        // Check null input and whether the number of students is valid.
        if (arr == null || m <= 0 || m > arr.length) {
            return null;
        }

        // Sort the array using Merge Sort.
        mergeSort(arr, 0, arr.length - 1);

        // Store the smallest difference found so far.
        int minDifference = Integer.MAX_VALUE;
        int bestIndex = 0;

        // Examine every consecutive group of m packets.
        for (int i = 0; i <= arr.length - m; i++) {
            int difference = arr[i + m - 1] - arr[i];

            // Update the minimum difference.
            if (difference < minDifference) {
                minDifference = difference;
                bestIndex = i;
            }
        }

        // Store the selected packets.
        int[] selectedPackets = new int[m];
        for (int i = 0; i < m; i++) {
            selectedPackets[i] = arr[bestIndex + i];
        }

        return selectedPackets;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of chocolate packets: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of packets!");
            input.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter the chocolates in each packet:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Enter number of students: ");
        int m = input.nextInt();

        int[] result = findMinDifference(arr, m);

        if (result == null) {
            System.out.println("Invalid number of students!");
        } else {
            int minDifference = result[m - 1] - result[0];
            System.out.println("Selected packets: " + Arrays.toString(result));
            System.out.println("Minimum difference: " + minDifference);
        }

        input.close();
    }
}

/*
 * Operation                         Time Complexity
 * Merge Sort                        O(n log n)
 * Examining consecutive groups      O(n)
 *
 * Why is Merge Sort O(n log n)?
 * - The array is divided into approximately log n levels.
 * - At each level, merging processes a total of n elements.
 * - Therefore, the total complexity is O(n log n).
 *
 * Why is examining the groups O(n)?
 * The loop checks n - m + 1 groups. Each group requires only two
 * array accesses and one subtraction, so each iteration takes O(1).
 */
