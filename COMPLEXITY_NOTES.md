# Lab 8 - Complexity Notes

## Exercise 1: Chocolate Distribution Using Merge Sort

Let `n` be the number of chocolate packets and `m` the number of students.

| Operation | Time complexity | Explanation |
|---|---:|---|
| Merge Sort | `O(n log n)` | The array is divided into approximately `log n` levels. Each level merges a total of `n` elements. |
| Examining consecutive groups | `O(n)` | The loop checks `n - m + 1` groups. Each group uses two array accesses and one subtraction, which is `O(1)`. |
| Copying the selected group | `O(m)` | Exactly `m` selected packet values are copied into a new array. |

Overall, sorting dominates, so the overall time complexity is `O(n log n)`. The merge implementation allocates a temporary array of length `n` for each merge call; the auxiliary storage used by a merge is `O(n)`, with recursive call-stack depth `O(log n)`.

## Exercise 2: Kth Smallest and Kth Largest Using Quickselect

Let `n` be the number of array elements.

| Operation | Average time | Worst-case time |
|---|---:|---:|
| Lomuto partition | `O(n)` per full active range | `O(n)` per full active range |
| Quickselect | `O(n)` | `O(n²)` |
| Two independent selections | `O(n)` total asymptotically | `O(n²)` total asymptotically |

Quickselect is average `O(n)` because each partition usually reduces the active search range substantially, and only one side of the pivot is processed. Its worst case is `O(n²)` when the pivot repeatedly produces highly unbalanced partitions, for example when the last-element pivot is repeatedly an extreme element.

The two searches use separate `arr.clone()` copies. Each clone requires `O(n)` time and `O(n)` additional space. Quickselect itself is iterative, so it does not add recursive call-stack space. The overall auxiliary array space for the two copies is `O(n)`.

## Assumptions and implementation notes

- The assignment states that all array elements are distinct for Exercise 2.
- `k` is one-based and is validated using `k < 1 || k > n`.
- The kth-smallest target index is `k - 1`.
- The kth-largest target index is `n - k`.
- `Arrays.sort()` is not used in the Quickselect solution.
