# Problem: Check if Two Strings Differ by Exactly One Character

## Problem Description
Given two strings `s1` and `s2`, determine whether they differ at exactly one position.

The strings must:
- have the same length
- differ in exactly one character

If they are identical, the answer is `false`. If they differ in more than one position, the answer is also `false`.

**Method signature:**

```java
public boolean differByOne(String s1, String s2)
```

## Example Input / Output
**Input:** `"abc"`, `"abd"`  
**Output:** `true`

**Input:** `"abc"`, `"abc"`  
**Output:** `false`

## Approach Explanation (Character-by-character Comparison)
This problem is solved by scanning both strings from left to right and comparing characters at the same index.

Maintain a counter for mismatched positions:
- if characters are different, increment the counter
- if the counter becomes greater than `1`, return `false` immediately

At the end, return `true` only when the mismatch count is exactly `1`.

This is a direct linear scan and works efficiently because each index is visited once.

## Algorithm Steps
1. If either string is `null`, return `false`.
2. If `s1.length() != s2.length()`, return `false`.
3. Initialize `diffCount = 0`.
4. Traverse both strings using the same index.
5. If `s1.charAt(i) != s2.charAt(i)`, increment `diffCount`.
6. If `diffCount > 1`, return `false`.
7. After traversal, return `diffCount == 1`.

## Code Implementation
```java
public boolean differByOne(String s1, String s2) {
    if (s1 == null || s2 == null) {
        return false;
    }

    if (s1.length() != s2.length()) {
        return false;
    }

    int diffCount = 0;

    for (int i = 0; i < s1.length(); i++) {
        if (s1.charAt(i) != s2.charAt(i)) {
            diffCount++;
            if (diffCount > 1) {
                return false;
            }
        }
    }

    return diffCount == 1;
}
```

## Time & Space Complexity
- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`

## Edge Cases Considered
- Strings of different lengths -> return `false`
- Identical strings -> return `false`
- Strings differing at exactly one position -> return `true`
- Strings differing at multiple positions -> return `false`
- Single-character strings such as `"a"` and `"b"` -> return `true`
- Empty strings (`""` and `""`) -> return `false`
- `null` input values -> return `false`

## Follow-up Discussion
### 1) What if strings can have different lengths (insert/delete allowed)?
That becomes an edit-distance style problem with one allowed insertion, deletion, or replacement.

For this variant:
- if length difference is greater than `1`, return `false`
- use two pointers to compare both strings
- allow one mismatch where one pointer may advance differently

This is commonly framed as checking whether two strings are one edit apart.

### 2) How is this related to Hamming Distance?
For strings of equal length, this problem is exactly checking whether the Hamming Distance is `1`.

Hamming Distance counts how many positions contain different characters. Here, the answer is `true` only when that value is exactly one.

### 3) How would you extend this to allow at most one difference?
Change the final condition from:

```java
return diffCount == 1;
```

to:

```java
return diffCount <= 1;
```

That would make identical strings return `true` as well.

### 4) What if strings are extremely large?
For very large inputs:
- keep the early exit when differences exceed one
- avoid copying or transforming the strings
- process characters sequentially to minimize memory usage

If the input is streamed rather than fully loaded, the same comparison idea can be adapted using buffered or chunk-based reading.

## How to Build and Run (Maven Commands)
Run from this project directory:

```bash
mvn clean compile
mvn test
mvn clean package
```

If an executable main class is configured later:

```bash
mvn exec:java -Dexec.mainClass="com.example.checkiftwostringsdifferbyonecharacter.App"
```

## Project Structure Overview
```text
check-if-two-strings-differ-by-one-character/
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       └── ... (solution classes)
    └── test
        └── java
            └── ... (unit tests)
```

> Note: This task generates documentation only (`README.md`). No Java implementation or test class is created here.
