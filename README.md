<div align="center">

# ☕ Java Practice & DSA Vault

**A structured collection of Core Java fundamentals, Pattern challenges, and Data Structures & Algorithms practice problems.**

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Files](https://img.shields.io/badge/Programs-46%20Classes-2ea44f?style=for-the-badge)
![Packages](https://img.shields.io/badge/Packages-10%20Modules-0366d6?style=for-the-badge)
![IDE](https://img.shields.io/badge/IDE-VS%20Code-007ACC?style=for-the-badge&logo=visualstudiocode&logoColor=white)

[Explore Tracks](#-learning-map) • [Interactive Index](#-interactive-problem--code-index) • [Run Locally](#-quick-start) • [Conventions](#-conventions)

</div>

---

## 🗺️ Learning Map

```mermaid
flowchart LR
    A["☕ Core Java (31)"] --> A1["fundamentals (7)"]
    A --> A2["conditionals (8)"]
    A --> A3["math_and_loops (6)"]
    A --> A4["arrays_arraylist (3)"]
    A --> A5["strings (4)"]
    A --> A6["patterns (3)"]

    B["🧠 Data Structures & Algorithms (15)"] --> B1["arrays (4)"]
    B --> B2["sorting (3)"]
    B --> B3["maths (7)"]
    B --> B4["recursion (1)"]

    A --> B
```

---

## 📊 Repository Overview

| Track | Package Root | Modules | Programs | Focus Areas |
| :--- | :--- | :---: | :---: | :--- |
| **Core Java** | [`src/basics`](src/basics) | 6 | 31 | I/O, Control Flow, Loops, Arrays & ArrayList, Strings, Pattern Printing |
| **Data Structures & Algorithms** | [`src/dsa`](src/dsa) | 4 | 15 | Arrays, Searching, Sorting, Number Theory, Recursion |
| **Total** | **`src/`** | **10** | **46** | **Compiles cleanly with `javac` into `bin/`** |

---

## 📂 Interactive Problem & Code Index

> Click any section below to expand its full file index and jump straight to the source code.

<details open>
<summary><b>1. ☕ Core Java — <code>basics</code> (31 classes across 6 packages)</b></summary>

### 🔹 Fundamentals — [`src/basics/fundamentals`](src/basics/fundamentals)
| Class | Topic | Source |
| :--- | :--- | :--- |
| `HelloWorld` | First program & cross-package method call (`FactorialRecursion`) | [HelloWorld.java](src/basics/fundamentals/HelloWorld.java) |
| `CharStringIntInput` | Reading `String`, `char`, and `int` with `Scanner` | [CharStringIntInput.java](src/basics/fundamentals/CharStringIntInput.java) |
| `StudentDetailsInput` | Reading full-line student name, section, and roll number | [StudentDetailsInput.java](src/basics/fundamentals/StudentDetailsInput.java) |
| `OctalLiteralDemo` | Octal literal (`05`) arithmetic behavior in Java | [OctalLiteralDemo.java](src/basics/fundamentals/OctalLiteralDemo.java) |
| `PalindromeImportDemo` | Cross-package import demo calling `PalindromeNumber` | [PalindromeImportDemo.java](src/basics/fundamentals/PalindromeImportDemo.java) |
| `compile_time_strriping` | Underscore separators in numeric literals (Java 7+) | [compile_time_strriping.java](src/basics/fundamentals/compile_time_strriping.java) |
| `postIncrimentOperator` | Post-increment self-assignment behavior (`x = x++`) | [postIncrimentOperator.java](src/basics/fundamentals/postIncrimentOperator.java) |

### 🔹 Conditionals — [`src/basics/conditionals`](src/basics/conditionals)
| Class | Topic | Source |
| :--- | :--- | :--- |
| `VotingEligibility` | Age validation using `if-else` | [VotingEligibility.java](src/basics/conditionals/VotingEligibility.java) |
| `OddEvenDetector` | Parity check using modulo operator | [OddEvenDetector.java](src/basics/conditionals/OddEvenDetector.java) |
| `WeirdNumberCheck` | Conditional branching challenge (`Weird` / `Not Weird`) | [WeirdNumberCheck.java](src/basics/conditionals/WeirdNumberCheck.java) |
| `DanglingElseDemo` | Nested `if` without braces and dangling-`else` binding | [DanglingElseDemo.java](src/basics/conditionals/DanglingElseDemo.java) |
| `TriangleTypeChecker` | Triangle validity & Equilateral / Isosceles / Scalene check | [TriangleTypeChecker.java](src/basics/conditionals/TriangleTypeChecker.java) |
| `ElectricityBillCalculator` | Tiered slab billing calculation | [ElectricityBillCalculator.java](src/basics/conditionals/ElectricityBillCalculator.java) |
| `AirlineBaggageFeeCalculator` | Multi-rule fee engine (class, weight, flyer bonus, discount, cap) | [AirlineBaggageFeeCalculator.java](src/basics/conditionals/AirlineBaggageFeeCalculator.java) |
| `PrimitiveDataTypeFit` | Checking `byte`, `short`, `int`, `long` range boundaries | [PrimitiveDataTypeFit.java](src/basics/conditionals/PrimitiveDataTypeFit.java) |

### 🔹 Math & Loops — [`src/basics/math_and_loops`](src/basics/math_and_loops)
| Class | Topic | Source |
| :--- | :--- | :--- |
| `BasicArithmeticOperations` | Addition, subtraction, multiplication, division, remainder | [BasicArithmeticOperations.java](src/basics/math_and_loops/BasicArithmeticOperations.java) |
| `ConsoleCalculator` | Interactive loop-based CLI calculator (`+`, `-`, `*`, `/`, `%`) | [ConsoleCalculator.java](src/basics/math_and_loops/ConsoleCalculator.java) |
| `FibonacciSeries` | Custom-seed Fibonacci sequence & $n$-th term lookup | [FibonacciSeries.java](src/basics/math_and_loops/FibonacciSeries.java) |
| `PowerSeriesGenerator` | Multi-query geometric power-of-2 series generator | [PowerSeriesGenerator.java](src/basics/math_and_loops/PowerSeriesGenerator.java) |
| `PrimeNumberCounter` | Counting prime numbers below $n$ | [PrimeNumberCounter.java](src/basics/math_and_loops/PrimeNumberCounter.java) |
| `FactorialRecursion` | Recursive factorial helper class | [FactorialRecursion.java](src/basics/math_and_loops/FactorialRecursion.java) |

### 🔹 Arrays & ArrayList — [`src/basics/arrays_arraylist`](src/basics/arrays_arraylist)
| Class | Topic | Source |
| :--- | :--- | :--- |
| `ArraySum` | Dynamic array input and element sum | [ArraySum.java](src/basics/arrays_arraylist/ArraySum.java) |
| `arraylist_basic` | Collecting alternate array elements into an `ArrayList` | [arraylist_basic.java](src/basics/arrays_arraylist/arraylist_basic.java) |
| `Array_with_All_Palindromes` | Checking whether every element in an array is a palindrome | [Array_with_All_Palindromes.java](src/basics/arrays_arraylist/Array_with_All_Palindromes.java) |

### 🔹 Strings — [`src/basics/strings`](src/basics/strings)
| Class | Topic | Source |
| :--- | :--- | :--- |
| `StringPalindrome` | String palindrome check using `StringBuilder.reverse()` | [StringPalindrome.java](src/basics/strings/StringPalindrome.java) |
| `DefangingIPAddress` | Defanging an IPv4 address using `StringBuilder` (`.` → `[.]`) | [DefangingIPAddress.java](src/basics/strings/DefangingIPAddress.java) |
| `stringQuestion01` | Sum of lengths, lexicographical comparison, and capitalizing first letter | [stringQuestion01.java](src/basics/strings/stringQuestion01.java) |
| `substringWithoutLibFunction` | Extracting a substring range without using `String.substring()` | [substringWithoutLibFunction.java](src/basics/strings/substringWithoutLibFunction.java) |

### 🔹 Patterns — [`src/basics/patterns`](src/basics/patterns)
| Class | Topic | Source |
| :--- | :--- | :--- |
| `BasicPatterns` | Square, right-triangle, inverted, and number triangle patterns | [BasicPatterns.java](src/basics/patterns/BasicPatterns.java) |
| `HollowSquarePattern` | Hollow `@` border square pattern | [HollowSquarePattern.java](src/basics/patterns/HollowSquarePattern.java) |
| `StarAndNumberPatterns` | 12 classic star, pyramid, diamond, and number patterns | [StarAndNumberPatterns.java](src/basics/patterns/StarAndNumberPatterns.java) |

</details>

<details open>
<summary><b>2. 🧠 Data Structures & Algorithms — <code>dsa</code> (15 classes across 4 packages)</b></summary>

### 🔹 Arrays & Searching — [`src/dsa/arrays`](src/dsa/arrays)
| Class | Highlights | Source |
| :--- | :--- | :--- |
| `ArrayListDemo` | Basic `ArrayList<Integer>` usage | [ArrayListDemo.java](src/dsa/arrays/ArrayListDemo.java) |
| `ArraySearchAndOperations` | Binary Search (Asc/Desc/Order-Agnostic), Floor, Search Insert, Next Greatest Letter, Subarrays, Reach Number | [ArraySearchAndOperations.java](src/dsa/arrays/ArraySearchAndOperations.java) |
| `ArrayPracticePlayground` | Scratchpad for testing array utilities and sorting | [ArrayPracticePlayground.java](src/dsa/arrays/ArrayPracticePlayground.java) |
| `MinimumSwapsDigitSum` | Computing digit sums for sorting array elements by digit sum | [MinimumSwapsDigitSum.java](src/dsa/arrays/MinimumSwapsDigitSum.java) |

### 🔹 Sorting — [`src/dsa/sorting`](src/dsa/sorting)
| Class | Highlights | Source |
| :--- | :--- | :--- |
| `SortingAlgorithms` | Bubble Sort, Selection Sort, Insertion Sort (Asc & Desc), and Cycle Sort | [SortingAlgorithms.java](src/dsa/sorting/SortingAlgorithms.java) |
| `CycleSortProblems` | Missing Number & Find All Disappeared Numbers using Cycle Sort | [CycleSortProblems.java](src/dsa/sorting/CycleSortProblems.java) |
| `SortArrayByParity` | Partitioning even/odd elements using bubble pass and two pointers | [SortArrayByParity.java](src/dsa/sorting/SortArrayByParity.java) |

### 🔹 Math & Number Theory — [`src/dsa/maths`](src/dsa/maths)
| Class | Highlights | Source |
| :--- | :--- | :--- |
| `SieveOfEratosthenes` | Optimized prime counting up to $\sqrt{n}$ | [SieveOfEratosthenes.java](src/dsa/maths/SieveOfEratosthenes.java) |
| `ReverseInteger` | Digit reversal with 32-bit signed integer overflow check | [ReverseInteger.java](src/dsa/maths/ReverseInteger.java) |
| `PalindromeNumber` | Integer palindrome validation without string conversion | [PalindromeNumber.java](src/dsa/maths/PalindromeNumber.java) |
| `happyNumber` | Digit-square sum cycle detection (`1` or `4`) | [happyNumber.java](src/dsa/maths/happyNumber.java) |
| `ThreeDivisors` | Checking whether a number has exactly three divisors | [ThreeDivisors.java](src/dsa/maths/ThreeDivisors.java) |
| `AlternatingDigitSum` | Alternating sign digit sum problem template | [AlternatingDigitSum.java](src/dsa/maths/AlternatingDigitSum.java) |
| `SubtractProductAndSum` | Product of digits minus sum of digits (`O(log N)` time, `O(1)` space) | [SubtractProductAndSum.java](src/dsa/maths/SubtractProductAndSum.java) |

### 🔹 Recursion — [`src/dsa/recursion`](src/dsa/recursion)
| Class | Highlights | Source |
| :--- | :--- | :--- |
| `RecursionAlgorithms` | Recursive Binary Search and Fibonacci | [RecursionAlgorithms.java](src/dsa/recursion/RecursionAlgorithms.java) |

</details>

---

## 🚀 Quick Start

### Prerequisites
- **JDK 17+** (or any modern JDK)
- **VS Code** with the *Extension Pack for Java* (optional)

### Compile All Packages
```bash
mkdir -p bin
javac -d bin $(find src -name "*.java")
```

### Run Any Class
Pass the fully qualified package + class name to `java -cp bin`:

```bash
# Run HelloWorld
java -cp bin basics.fundamentals.HelloWorld

# Run Interactive Console Calculator
java -cp bin basics.math_and_loops.ConsoleCalculator

# Run Star & Number Patterns
java -cp bin basics.patterns.StarAndNumberPatterns

# Run Cycle Sort Problems
java -cp bin dsa.sorting.CycleSortProblems
```

---

## 📐 Conventions

- **Packages** follow standard lowercase Java hierarchy (`basics.*` and `dsa.*`).
- **Classes** use clear `PascalCase` names matching their topic or problem.
- **Build Artifacts** (`bin/`, `*.class`) are excluded via [`.gitignore`](.gitignore) to keep the repository clean.

---

<div align="center">

*Consistent daily practice builds strong algorithmic intuition.* 🚀

</div>
