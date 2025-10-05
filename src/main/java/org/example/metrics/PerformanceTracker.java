package org.example.metrics;

/**
 * Simple performance tracker used across algorithms.
 * Tracks comparisons, swaps, array accesses and time.
 */
public class PerformanceTracker {
    private long comparisons = 0;
    private long swaps = 0;
    private long arrayReads = 0;
    private long arrayWrites = 0;
    private long startTimeNs = 0;
    private long endTimeNs = 0;

    public void startTimer() { startTimeNs = System.nanoTime(); }
    public void stopTimer() { endTimeNs = System.nanoTime(); }
    public long elapsedNanos() { return endTimeNs - startTimeNs; }

    public void incComparisons(long v) { comparisons += v; }
    public void incSwaps(long v) { swaps += v; }
    public void incArrayReads(long v) { arrayReads += v; }
    public void incArrayWrites(long v) { arrayWrites += v; }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public long getArrayReads() { return arrayReads; }
    public long getArrayWrites() { return arrayWrites; }

    public void reset() {
        comparisons = swaps = arrayReads = arrayWrites = 0;
        startTimeNs = endTimeNs = 0;
    }

    public String toCsvRow(int n, String distribution, int trial) {
        return String.format("%d,%s,%d,%d,%d,%d,%d", n, distribution, trial, elapsedNanos(), comparisons, swaps, arrayReads + arrayWrites);
    }

    @Override
    public String toString() {
        return String.format("time(ns)=%d, comparisons=%d, swaps=%d, arrayAccesses=%d",
                elapsedNanos(), comparisons, swaps, arrayReads + arrayWrites);
    }
}