package org.example.algos;


import org.example.metrics.PerformanceTracker;

/**
 * Selection Sort implementation with small but practical optimizations:
 * - Pre-check for already-sorted array (O(n)) to early-terminate for sorted input
 * - Avoid unnecessary swaps (only swap when minIndex != i)
 * - Counts key operations via PerformanceTracker
 *
 * The algorithm remains O(n^2) in worst/average case, but benefits from early exit on
 * already-sorted or nearly-sorted inputs via the pre-check.
 */
public class SelectionSort {

    private final PerformanceTracker tracker;

    public SelectionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    // Public API: sorts array in-place and returns the tracker (for convenience)
    public PerformanceTracker sort(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("Input array cannot be null");
        tracker.reset();
        tracker.startTimer();

        int n = arr.length;
        // Early check: is already sorted? single pass O(n)
        boolean alreadySorted = true;
        for (int i = 1; i < n; i++) {
            tracker.incArrayReads(2); // read arr[i-1] and arr[i]
            tracker.incComparisons(1);
            if (arr[i - 1] > arr[i]) { alreadySorted = false; break; }
        }
        if (alreadySorted) {
            tracker.stopTimer();
            return tracker;
        }

        // Standard selection sort with minimal swaps
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            tracker.incArrayReads(1); // arr[minIndex]
            for (int j = i + 1; j < n; j++) {
                tracker.incArrayReads(1); // arr[j]
                tracker.incComparisons(1);
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                    tracker.incArrayReads(1); // new arr[minIndex] read
                }
            }
            if (minIndex != i) {
                swap(arr, i, minIndex);
            }
            // Optional early termination: if remaining portion is already sorted (rare) - we skip added checks here to keep complexity simple
        }

        tracker.stopTimer();
        return tracker;
    }

    private void swap(int[] arr, int i, int j) {
        tracker.incArrayReads(2);
        tracker.incArrayWrites(2);
        tracker.incSwaps(1);
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }

    // Utility: verify array is sorted (non-decreasing)
    public static boolean isSorted(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("Input array cannot be null");
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) return false;
        }
        return true;
    }
}
