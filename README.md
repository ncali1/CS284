# CS 284 - Data Structures (Java)

Homework: a binary-number class, complexity exercises, a doubly linked list with an index, a Huffman tree and a treap, each with JUnit 5 tests.

## How to run

Java with JUnit 5. The classes are in package `Homeworks`.

```bash
javac -d out -cp junit-platform-console-standalone.jar *.java
java -jar junit-platform-console-standalone.jar -cp out --scan-classpath
```

## Projects

| Project | Changes | Checked |
|---|---|---|
| IDLList.java | 6 fixes | `IDLListTest`: all 9 pass. (Across the whole repo, 15 of the 16 original tests failed.) |
| Treap.java | 3 fixes | `TreapTest`: 3 passed. |
| HuffmanTree.java | 3 fixes | `HuffmanTreeTest`: 7 passed. |
| BinaryNumber.java | 5 fixes | `BinaryNumberTest`: 6 passed. |
| Complexity.java | 2 fixes | - |

## Changes in detail

The original code and structure were kept; each item below says what was wrong and what was done.

### IDLList.java - indexed doubly linked list

A doubly linked list that also keeps an `ArrayList` of its nodes for O(1) access by index.

- `add(elem)` never updated the index list, so `get` failed on any list built with it.
- `add(index, elem)` rejected inserting at the end, linked the new node's prev/next backwards, and on an empty list fell through and added the element twice.
- `append` never set the new tail's `prev`.
- `removeAt` always started from the head instead of the requested index, and its bounds check allowed `index == size`.
- `toString` used `new StringBuilder('[')` (a capacity of 91, not a '[') and printed a leading comma.
- Tests: several expected values were wrong (e.g. expecting `5` at index 0 after inserting it at index 1, `assertEquals(size, remove(3))` comparing a number with a boolean).

*Checked:* `IDLListTest`: all 9 pass. (Across the whole repo, 15 of the 16 original tests failed.)

### Treap.java - treap (BST + heap on random priorities)

Insertion with rotations, deletion and search.

- `delete`: when a node had only a right child it returned the (null) left child, dropping the whole right subtree.
- `find` searched both subtrees (O(n)); it now follows the BST order.
- Tests called `find` with priorities (e.g. `find(45)`) and expected `true`; fixed, and added a test for the delete bug.

*Checked:* `TreapTest`: 3 passed.

### HuffmanTree.java - Huffman coding

Builds a Huffman tree from text, then encodes and decodes.

- A string with only one distinct character produced an empty code; it now uses a one-bit code.
- Characters outside 0-255 now raise a clear error instead of `ArrayIndexOutOfBounds`.
- The tests compared against one exact bit pattern, but Huffman trees are not unique when counts tie (and tie order depends on the Java version). The tests now check round-trips and other properties every valid tree has.

*Checked:* `HuffmanTreeTest`: 7 passed.

### BinaryNumber.java - binary numbers as int arrays

Conversion, bitwise and/or, shifting and addition.

- `add` padded the shorter number at the wrong offset (an out-of-bounds error whenever lengths differed) and modified the argument as a side effect.
- `bitShift` ignored left shifts (direction -1) and only printed a message for negative amounts.
- `bwor`/`bwand` silently returned zeros for different lengths; they now throw.
- `toDecimal` used floating-point `Math.pow`; now integer arithmetic.
- Added `BinaryNumberTest`.

*Checked:* `BinaryNumberTest`: 6 passed.

### Complexity.java - loops with known running times

- `method3` (meant to be O(log n)) looped `while i < 0`, so it never ran; changed to `i < n`.
- Added the missing complexity comment for `method6`.
