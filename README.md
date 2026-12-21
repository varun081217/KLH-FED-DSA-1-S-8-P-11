# ExamDesk – Duplicate Attendance

## Week 1: Duplicate Attendance Detection

### 1. Project Overview
ExamDesk is a Java-based project designed to solve practical examination and evaluation problems using Data Structures and Algorithms.

The first module, **Duplicate Attendance**, identifies roll numbers entered more than once and generates an attendance report.

### 2. Problem Statement
Given a list of student roll numbers, the program must:
- Count the number of distinct roll numbers.
- Count how many different roll numbers are repeated.
- Identify the first roll number that appears for the second time.

### 3. Technologies Used
- Programming Language: Java
- Data Structures: Array and HashMap
- IDE: Java-supported IDE

### 4. Algorithm
1. Read the number of students.
2. Store all roll numbers in an integer array.
3. Create a HashMap to maintain the frequency of each roll number.
4. Traverse the array and update each roll number's frequency.
5. If its frequency becomes 1, increment `distinct`.
6. If its frequency becomes 2, increment `repeats` and record the first repeated roll number.
7. Display the final attendance report.

### 5. Sample Input

```text
Enter number of students: 6
Enter roll number 1: 101
Enter roll number 2: 102
Enter roll number 3: 103
Enter roll number 4: 101
Enter roll number 5: 104
Enter roll number 6: 102
```

### 6. Expected Output

```text
===== ATTENDANCE REPORT =====
Distinct roll numbers: 4
Repeated roll numbers: 2
First repeated roll number: 101
```

### 7. Complexity Analysis

| Type | Complexity | Explanation |
|---|---|---|
| Time | O(n) | Two loops process n roll numbers; HashMap operations take expected O(1) time each. |
| Space | O(n) | Array and HashMap store up to n entries. |

Here, `n` represents the number of students.

### 8. Concepts Learned
- Java arrays and loops
- HashMap and frequency counting
- `getOrDefault()` and `put()`
- Conditional statements
- Dry runs and edge-case testing
- Time and space complexity
- Big-O notation

### 9. Conclusion
The Duplicate Attendance module successfully identifies repeated student roll numbers using a HashMap. The solution achieves expected O(n) time complexity and O(n) space complexity.



## Week 4 – Grace Marks Calculator

### 1. Project Overview

The Grace Marks Calculator determines the minimum number of available grace-mark units required to reach a given target exactly.

This module uses recursion and dynamic programming with memoization to avoid repeated calculations and improve efficiency.

### 2. Problem Statement

Given a set of available grace-mark denominations and a target value, find the minimum number of units required to achieve the target exactly.

If the target cannot be achieved using the available denominations, display an appropriate message.

### 3. Technologies and Data Structures Used

- Programming Language: Java
- Data Structures: Arrays
- Concepts: Recursion, Dynamic Programming and Memoization

### 4. Version History

**v2.0 – Basic Grace Marks Calculator**
- Implemented recursive dynamic programming with memoization.
- Used fixed denominations `[1, 2, 5]`.
- Calculated the minimum number of units required.

**v2.1 – Dynamic Denominations**
- Allowed users to enter custom denominations.
- Added validation for non-positive and duplicate denominations.
- Handled targets that cannot be achieved.

**v2.2 – Optimal Solution Reconstruction**
- Introduced a `choice[]` array to store the denomination selected for each target.
- Reconstructed the optimal combination after calculating the minimum number of units.
- Displayed the selected denomination combination.
- Handled a target of zero separately.

### 5. Algorithm

1. Read the number of denominations.
2. Read and validate the denomination values.
3. Read the target grace marks.
4. Initialize the memoization array with `-2` to represent uncomputed states.
5. Check whether the target is already calculated.
6. Try every available denomination that does not exceed the remaining target.
7. Recursively calculate the minimum units required for the remaining amount.
8. Store the minimum result in the memoization array.
9. Store the selected denomination in the `choice[]` array.
10. Reconstruct and display the optimal denomination combination.

### 6. Sample Input

```text
No. of denominations: 3
Enter denominations:
1
3
4
Enter target grace marks: 6
```

### 7. Expected Output

```text
Minimum units required: 2
Selected combination: 3 + 3
```

### 8. Complexity Analysis

Let:
- `n` = target grace marks
- `k` = number of available denominations

| Type | Complexity | Explanation |
|---|---|---|
| Time | O(n × k) | Each target state is calculated once, checking up to k denominations. |
| Space | O(n) | Memoization and choice arrays store results; recursion stack can also reach O(n). |

### 9. Testing

The following scenarios were tested:

1. Standard denominations `[1, 2, 5]`, target `13`.
2. Custom denominations `[1, 3, 5, 10]`, target `13`.
3. Exact denomination match.
4. Zero target.
5. Unreachable target.
6. Greedy failure scenario `[1, 3, 4]`, target `6`.
7. Duplicate denominations.
8. Zero denomination.
9. Negative denomination.
10. Zero denomination count.

**Status:** Implemented and tested.

### 10. Concepts Learned

- Recursion and recursive problem solving.
- Dynamic Programming.
- Memoization.
- Arrays for storing computed results.
- Solution reconstruction using a choice array.
- Input validation and edge-case handling.
- Time and space complexity analysis.

### 11. Conclusion

The Grace Marks Calculator evolved through three versions, progressing from a basic recursive solution to a dynamic denomination-based implementation with optimal solution reconstruction.

The final implementation calculates the minimum number of grace-mark units required and displays the actual combination, demonstrating the practical application of dynamic programming and memoization.
