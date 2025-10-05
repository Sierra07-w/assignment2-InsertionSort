package org.example.cli;

import org.example.algos.SelectionSort;
import org.example.metrics.PerformanceTracker;

import java.util.*;

/**
 * CLI Benchmark Runner. Minimal argument parsing to keep things simple.
 * Example usage:
 * java -cp target/... cli.BenchmarkRunner --sizes 100,1000 --trials 3 --distribution random --out results.csv
 */
public class BenchmarkRunner {

    private static final Random rnd = new Random(12345);

    public static void main(String[] args) throws Exception {
        List<Integer> sizes = Arrays.asList(100, 1000, 10000);
        int trials = 3;
        String distribution = "random"; // random, sorted, reversed, nearly-sorted
        String out = "benchmark_results.csv";

        // parse args (very basic)
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--sizes":
                    sizes = parseSizes(args[++i]);
                    break;
                case "--trials":
                    trials = Integer.parseInt(args[++i]);
                    break;
                case "--distribution":
                    distribution = args[++i];
                    break;
                case "--out":
                    out = args[++i];
                    break;
                default:
                    System.err.println("Unknown arg: " + args[i]);
            }
        }

        CSVExporter csv = new CSVExporter(out);
        csv.writeHeader();

        for (int n : sizes) {
            for (int t = 1; t <= trials; t++) {
                int[] arr = generateArray(n, distribution);
                PerformanceTracker pt = new PerformanceTracker();
                SelectionSort ss = new SelectionSort(pt);
                ss.sort(arr);

                if (!SelectionSort.isSorted(arr)) {
                    System.err.println("Sorting failed for n=" + n + " distribution=" + distribution);
                }
                csv.appendRow(pt.toCsvRow(n, distribution, t));
                System.out.println("n=" + n + " trial=" + t + " -> " + pt);
            }
        }

        System.out.println("Benchmark complete. CSV -> " + out);
    }

    private static List<Integer> parseSizes(String s) {
        String[] parts = s.split(",");
        List<Integer> out = new ArrayList<>();
        for (String p : parts) {
            try {
                out.add(Integer.parseInt(p.trim()));
            } catch (NumberFormatException ex) {
                System.err.println("Invalid size ignored: " + p);
            }
        }
        return out;
    }

    private static int[] generateArray(int n, String distribution) {
        int[] a = new int[n];
        switch (distribution) {
            case "sorted":
                for (int i = 0; i < n; i++) a[i] = i;
                break;
            case "reversed":
                for (int i = 0; i < n; i++) a[i] = n - i;
                break;
            case "nearly-sorted":
            case "nearly_sorted":
                for (int i = 0; i < n; i++) a[i] = i;
                int swaps = Math.max(1, n / 100); // 1% disorder
                for (int s = 0; s < swaps; s++) {
                    int i = rnd.nextInt(n);
                    int j = rnd.nextInt(n);
                    int tmp = a[i]; a[i] = a[j]; a[j] = tmp;
                }
                break;
            case "random":
            default:
                for (int i = 0; i < n; i++) a[i] = rnd.nextInt();
                break;
        }
        return a;
    }
}
