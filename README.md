# Combinatorics Backtracking Tutorial: Variable Subsets

This project demonstrates a classic **Depth-First Search (DFS) Backtracking** algorithm to calculate all possible combinations of a variable subset size ($r$) from a given pool of unique elements ($n$).

The code has been streamlined and optimized into a single, self-contained class (`ComboCalculator.java`) to strip away unnecessary input handling and focus entirely on the core algorithmic logic.

---

## The Combinatorics Formula
The total number of unique combinations is calculated using the standard mathematical formula:

$$C(n, r) = \frac{n!}{r!(n - r)!}$$

Where:
* **$n$** = The total number of elements in the source pool.
* **$r$** = The target subset size (the limit).

---

## How the Algorithm Works (Execution Tree)
The algorithm builds a tree layout to find combinations without generating duplicate sets (e.g., it finds `abc` but skips `bac` or `cba`). It uses a moving `cursor` index to ensure it only reads elements from left to right.

Given a set of elements `[a, b, c, d]` and a combination limit of `r = 3`:

```text
       ___________________________________________________________________________________
      |                                       root                                        |
      |___________________________________________________________________________________|
           /                         |                          |                      \
         [a]bcd                     [b]cd                      [c]d                     [d]
       /   \     \                 /  \                      /                            \
    [ab]cd [ac]d [ad]           [bc]d  [bd]               [d]                            -cut-
     /   \     \     \          /        \               /       
 [abc]d  [abd] [acd] -cut-    [bcd]      -cut-        -cut-                               Limit r = 3
----------------------------------------------------------------------------------------------------------
Result:     abc     abd   acd          bcd

Total number of combinations:
Formula = n!/r!(n-r)!   where n = total number of elements, r = limit of element size in each combination
{size of set}! = 4! /3!(4-3)!= 4

---
```
## Project Structure
This project follows a clean, single-class Maven architecture to keep learning friction to a minimum:

```text
combinatorics-tutorial/
├── src/
│   └── main/
│       └── java/
│           └── org/
│               └── calcute/
│                   └── combinatorics/
│                       └── ComboCalculator.java
├── pom.xml
└── README.md
```
## How to Run the Tutorial

### Via IntelliJ IDEA
1. Open the file ComboCalculator.java.
2. Click the green Run arrow next to the main method line.
3. The interactive console output will display the complete subsets run for $r = 4, 3, 2, 1$.

### Via Maven Terminal
To compile and execute the sequential demo suite instantly from your terminal, run:

Bash

```text
mvn clean compile exec:java -Dexec.mainClass="org.calculate.combinatorics.ComboCalculator"
```
