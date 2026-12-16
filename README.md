# JavaLabs

A collection of Java laboratory projects covering numerical algorithms, data structures, Swing desktop interfaces, and design patterns. Each lab is a standalone IntelliJ IDEA project that uses the Java standard library and builds without Maven or Gradle.

## Laboratory Work

| Laboratory Work | Description | Technologies & Concepts |
| --- | --- | --- |
| [Lab 3 — Matrix Algorithms](laba3/) | Generates Pascal’s triangle, solves systems of linear equations, computes matrix inverses, and finds local extrema in a matrix. | Two-dimensional and jagged arrays, recursion, `Scanner`, custom exceptions, back substitution, Cramer’s rule, cofactor expansion |
| [Lab 4 — Binary Search Tree](laba4/) | Implements a generic binary search tree with insertion, lookup, deletion, and three traversal orders. The console demo uses numeric values. | Bounded generics, `Comparable`, recursive preorder, inorder, and postorder traversals |
| [Lab 4 — Comparator Variant](laba4Comparator/) | Demonstrates the binary search tree with chicken records ordered first by mass and then by age. | Generics, `Comparable`, chained `Comparator`s, method references |
| [Lab 5 — Progression Calculator](laba5/) | Computes terms and sums for arithmetic and geometric progressions, including the sum of a convergent infinite geometric series. The console demo writes its results to text files. | Abstract classes, inheritance, polymorphism, series formulas, `FileWriter`, try-with-resources |
| [Lab 5 — Progression Calculator GUI](laba5Interface/) | Lets users choose a progression type, enter its parameters, preview the first terms, and export the terms and sum to a text file. | Swing, AWT event handling, `JComboBox`, `JFileChooser`, polymorphism |
| [Lab 6 — Student Results and Subjects](laba6/) | Loads student results from a text file, accepts manual entries, and lists unique subjects in sorted order. | Swing, `Scanner`, `ArrayList`, `TreeSet`, iterators, Stream API |
| [Lab 7, Part 1 — Movable Button](laba7/) | Displays cursor coordinates and lets users reposition a button by clicking or Ctrl-dragging. Typing while the button has focus edits its label. | Swing, AWT mouse and keyboard events, absolute positioning |
| [Lab 7, Part 2 — Interactive Survey](laba7p2/) | Displays a yes/no question about a student stipend. The Yes button moves to a random position on hover, and the No button opens a message dialog. | Swing, mouse and action listeners, `Random`, `JOptionPane` |
| [Lab 8 — Drawing Canvas](laba8/) | Provides a scrollable canvas for mouse drawing with preset or custom colors. It can open images and save drawings as PNG files. | Swing, AWT graphics, `BufferedImage`, custom painting, `JColorChooser`, `ImageIO` |
| [Lab 9 — Tabbed Swing Controls](laba9/) | Demonstrates moving selected items between lists, a numbered button grid with mouse feedback, and grouped radio buttons with different icons for each state. | `JTabbedPane`, `JList`, `DefaultListModel`, layout managers, `ButtonGroup`, `ImageIcon` |
| [Lab 10 — Generic Map and Iterator](laba10/) | Stores key-value pairs in parallel lists and demonstrates bulk insertion, linear lookup, comparison, and traversal. | Generics, `ArrayList`, `Vector`, Iterator pattern |
| [Lab 11, Part 1 — Keyboard Event Observer](laba11/) | Sends keypress events to two observers. One displays the latest key, and the other appends it to a log. | Swing, `KeyListener`, Observer pattern |
| [Lab 11, Part 2 — Subject Processing Strategies](laba11p2/) | Loads student results from text or accepts manual entries. Users can switch between iterator-based and stream-based processing to produce a sorted list of unique subjects. | Swing, `Scanner`, `TreeSet`, Stream API, Strategy pattern |
| [Lab 11, Part 3 — Map Entry Visitor](laba11p3/) | Traverses a custom map and uses a visitor to report the runtime types of its keys and values. | Generics, runtime type inspection, Iterator and Visitor patterns |
| [Lab 12, Part 1 — Passive Model MVC](laba12p1/) | Provides a GUI for adding and clearing key-value pairs. The controller refreshes the view after updating the map. | Swing, generics, reflective input conversion, MVC, Iterator pattern |
| [Lab 12, Part 2 — Active Model MVC](laba12p2/) | Provides the same map controls with a model that notifies the view when entries are added or cleared. | Swing, generics, reflective input conversion, MVC, Observer and Iterator patterns |
| [Lab 13 — XML Student Results](laba13/) | Imports student results using a SAX parser and extracts sorted, unique subjects with either an iterator or a stream. The source also includes an alternative DOM reader. | Swing, Java XML APIs (SAX and DOM), `TreeSet`, Stream API, Strategy pattern |

## Run in IntelliJ IDEA

1. Clone or extract the repository. In IntelliJ IDEA, choose **File → Open** and select the folder for the lab you want to run.
2. Set **Project SDK** to **JDK 26** under **File → Project Structure → Project**, as configured in the included project files.
3. Open the class under `src` that contains `main` and click the run icon next to the method. Use `Main` for most projects. Use `DuringClass` for Lab 4 and its Comparator variant, and choose an exercise class for Lab 3.

For the following labs, set **Program arguments** in **Run → Edit Configurations**.

| Lab | Class | Program arguments |
| --- | --- | --- |
| [Lab 3](laba3/) | `Example` | Number of rows, such as `5`. |
| [Lab 3](laba3/) | `Example2`, `z1`, `z2`, `z3`, `z4` | Path to a text file in the format expected by the selected exercise. For `z4`, use the bundled `src/matrix.txt` with the lab folder as the working directory. |
| [Lab 4](laba4/) | `DuringClass` | Space-separated numbers, such as `32 24 54 12 40`. |
| [Lab 4 — Comparator Variant](laba4Comparator/) | `DuringClass` | Space-separated age and mass pairs, such as `3 18.3 2 12.0 4 21.0`. |
| [Lab 9](laba9/) | `Main` | Button grid rows and columns, such as `3 4`. |

The Lab 5 console demo uses a fixed Windows path for output. Use the Lab 5 GUI variant to choose an output location. Lab 9’s radio-button icons also use fixed Windows paths to the bundled PNG files. For Labs 6 and 11, Part 2, use the file chooser to open `src/example.txt`. For Lab 13, open `src/Students.xml`.
