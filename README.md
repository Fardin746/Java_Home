# Java_Home
Here we play with java

# Java Home

A small Java learning project for practicing programming fundamentals and basic algorithms.

## Contents

- **`Main.java`** — a simple “Hello” program with a loop.
- **`Java_Demo.java`** — searches an integer array for a target value and returns its index.

## Linear search

`Java_Demo.linearSearch(nums, target)` checks each array element in order:

- Returns the **index** of the first matching element.
- Returns `-1` if the target is not found.
- Runs in **O(n)** time and uses **O(1)** extra space.

The current example searches for `1` in `{2, 3, 4, 11, 44}`, so it prints:

```text
Element not found

## Binary search

`Java_Demo.binarySearch(nums, target)` searches a **sorted** integer array by repeatedly halving the range of values to check.

- Returns the index of the target if found.
- Returns `-1` if the target is not found.
- **The array must be sorted in ascending order.**
- Time complexity: **O(log n)**
- Extra space: **O(1)**

