
## 📘 Project Overview

This repository contains the full implementation for **Assignment 2, Pair 1 (Student B)** — **Selection Sort with Early Termination Optimizations**.

The project demonstrates:

* Implementation of **Selection Sort** with early-exit checks.
* **Performance tracking** of comparisons, swaps, and array accesses.
* **CLI-based benchmarking** with configurable input sizes and distributions.
* **JUnit tests** for validation and edge cases.

---

## 📁 Repository Structure

```
assignment2-selection-sort/
├── pom.xml
├── src/
│   ├── main/java/org/example/
│   │   ├── algos/SelectionSort.java
│   │   ├── metrics/PerformanceTracker.java
│   │   ├── cli/BenchmarkRunner.java
│   │   └── cli/CSVExporter.java
│   └── resources/
│
├── src/test/java/
│   └── org/example/SelectionSortTest.java
│
├── docs/
│   ├── analysis-report.pdf
│   └── performance-plots/
└── README.md
```

---

## ⚙️ Build Instructions

### Prerequisites

* Java 17+
* Maven 3.8+

### Build and Test

```bash
mvn clean test package
```

This compiles the project and runs all JUnit tests.

---

## 🚀 Run Benchmarks

You can run benchmarks using the CLI utility:

```bash
java -cp target/assignment2-selection-sort-1.0-SNAPSHOT.jar org.example.cli.BenchmarkRunner --sizes 100,1000,10000 --trials 3 --distribution random --out results.csv
```

### Available CLI Arguments

| Flag             | Description                                                      | Example                   |
| ---------------- | ---------------------------------------------------------------- | ------------------------- |
| `--sizes`        | Comma-separated list of input sizes                              | `--sizes 100,1000,10000`  |
| `--trials`       | Number of repetitions per input size                             | `--trials 5`              |
| `--distribution` | Input data type: `random`, `sorted`, `reversed`, `nearly-sorted` | `--distribution reversed` |
| `--out`          | Output CSV file for results                                      | `--out benchmark.csv`     |

Benchmark results are exported in CSV format with columns:

```
n,distribution,trial,time_ns,comparisons,swaps,array_accesses
```

---

## 🧠 Algorithm Overview

**Selection Sort** repeatedly selects the minimum element from the unsorted portion and places it at the beginning.

### Optimizations Implemented

1. **Early Termination Check** — if array is already sorted (O(n) pre-check), exit early.
2. **Conditional Swaps** — swap only when `minIndex != i` to reduce write operations.
3. **Metrics Tracking** — integrated `PerformanceTracker` logs comparisons, swaps, and accesses.

---

## 🧩 Testing

Tests are located in `SelectionSortTest.java` and include:

* Empty array
* Single element
* Duplicate values
* Already sorted array
* Reverse sorted array
* Random input array

Run tests with:

```bash
mvn test
```

---

## 📊 Performance Tracking

The `PerformanceTracker` class records:

* **Comparisons** — total element comparisons.
* **Swaps** — number of swaps performed.
* **Array Accesses** — total reads/writes.
* **Execution Time (ns)** — elapsed time per run.

Example output:

```
n=1000 trial=1 -> time(ns)=9234520, comparisons=499500, swaps=990, arrayAccesses=1498500
```

---

## 🧾 Report and Documentation

Place your analysis report and performance plots in the `docs/` folder:

```
docs/
 ├── analysis-report.pdf
 └── performance-plots/
```

---

## 🔀 Git Workflow

Recommended branch structure:

* `main` — final working release
* `feature/algorithm` — Selection Sort implementation
* `feature/metrics` — performance tracking
* `feature/testing` — unit tests
* `feature/cli` — benchmark CLI
* `feature/optimization` — further optimizations

Example commits:

```
init: setup Maven and base project
feat(algorithm): add optimized selection sort
feat(metrics): implement PerformanceTracker
feat(cli): add BenchmarkRunner for testing
perf(benchmark): export CSV results
fix(edge-cases): handle empty and single-element arrays
docs(readme): add build and usage guide
```

---

## 🧮 Complexity Analysis Summary

| Case                 | Time Complexity            | Space Complexity |
| -------------------- | -------------------------- | ---------------- |
| **Best (sorted)**    | O(n) *(early termination)* | O(1)             |
| **Average**          | Θ(n²)                      | O(1)             |
| **Worst (reversed)** | O(n²)                      | O(1)             |

The algorithm is **in-place**, requiring no additional memory beyond a few variables.
