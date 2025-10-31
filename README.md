# Sorting Algorithm Performance

## Overview
A comparative analysis of classic sorting algorithms in Java. The project measures and visualizes time and memory usage across different array sizes and algorithms.

## Implemented Algorithms
- **Insertion Sort** – O(n²)
- **Heap Sort** – O(n log n)
- **Merge Sort** – O(n log n)
- **Quick Sort (No Cutoff)** – Average O(n log n)
- **Quick Sort (Cutoff: 10, 50, 200)** – Optimized with Insertion Sort for small partitions

## Features
- Automatically generates arrays with random integers
- Benchmarks each sorting algorithm for various input sizes (50 → 10,000)
- Records time and memory usage
- Displays comparative performance graphs

## Usage
Run `Main.java` to execute benchmarks.  
The program:
1. Generates random arrays of different sizes
2. Applies each sorting algorithm independently
3. Logs time and memory data for analysis

## Observations
- **Heap Sort** and **Merge Sort** performed consistently fastest
- **Quick Sort with Cutoffs** offered improved performance for small arrays
- **Insertion Sort** efficiency dropped sharply for large n
