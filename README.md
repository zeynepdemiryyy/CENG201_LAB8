# CENG 201 - Lab 8: Sorting Algorithms (Merge and Quick)

## Student Information

- **Name:** SAFİYE ZEYNEP DEMİRYÜLEK
- **Student ID:** 240440010
- **Date:** 12/12/2026


## Project Structure

```text
CENG201_LAB8/
├── README.md
├── .gitignore
├── COMPLEXITY_NOTES.md
├── LAB8_Exercise1/
│   └── ChocolateDistribution.java
└── LAB8_Exercise2/
    └── QuickSelectKSmallLarge.java
```

## Exercise 1 - Chocolate Distribution Using Merge Sort

The program sorts the packet quantities in ascending order with Merge Sort. It then checks every consecutive group of `m` packets and selects the group whose last-minus-first difference is minimum.

### Compile and run

From the `CENG201_LAB8` directory:

```bash
javac LAB8_Exercise1/ChocolateDistribution.java
java -cp LAB8_Exercise1 ChocolateDistribution
```

### Sample input

```text
8
3 4 1 9 56 7 9 12
5
```

### Expected result

```text
Selected packets: [3, 4, 7, 9, 9]
Minimum difference: 6
```

The prompts are also displayed when running the program interactively.

## Exercise 2 - Kth Smallest and Kth Largest Using Quickselect

The program uses Lomuto partitioning with the last element as pivot. Iterative Quickselect continues only on the side that contains the target index. It does not use `Arrays.sort()`. Separate clones are used for the kth-smallest and kth-largest searches so the searches do not affect one another.

### Compile and run

```bash
javac LAB8_Exercise2/QuickSelectKSmallLarge.java
java -cp LAB8_Exercise2 QuickSelectKSmallLarge
```

### Sample input

```text
6
7 10 4 3 20 15
3
```

### Expected output

```text
--- Results ---
3th smallest element: 7
3th largest element: 10
```

## Complexity analysis

See [COMPLEXITY_NOTES.md](COMPLEXITY_NOTES.md) for the time and space complexity discussion.

## Git and GitHub submission

Run these commands from the project directory after reviewing the files:

```bash
git init
git checkout -b lab8-sorting-algorithms
git add README.md .gitignore COMPLEXITY_NOTES.md LAB8_Exercise1/ChocolateDistribution.java LAB8_Exercise2/QuickSelectKSmallLarge.java
git commit -m "feat: implement merge sort chocolate distribution and quickselect"

git add README.md COMPLEXITY_NOTES.md
git commit -m "docs: add lab 8 instructions and complexity analysis"

git remote add origin https://github.com/zeynepdemiryyy/ceng201_lab8.git
git push -u origin lab8-sorting-algorithms
```

Replace the repository URL placeholder with your own GitHub repository URL before pushing.
