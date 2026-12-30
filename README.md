# Java_Home
Here we play with java

# Java Home

A small Java learning project for practicing programming fundamentals and basic algorithms.

## Contents

- **`Main.java`** — a simple “Hello” program with a loop.
- **`LinearSearch.java`** — searches an integer array for a target value and returns its index.

## Linear search

`LinearSearch.linearSearch(nums, target)` checks each array element in order:

- Returns the **index** of the first matching element.
- Returns `-1` if the target is not found.
- Runs in **O(n)** time and uses **O(1)** extra space.

The current example searches for `1` in `{2, 3, 4, 11, 44}`, so it prints:

```text
Element not found