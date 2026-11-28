# Intern-Upstart-1
Arrays and Formatted Output
# ArrayStats

A simple command-line Java program that reads a list of numbers from the user and prints basic statistics about them: sum, average, largest, smallest, and the numbers in sorted order.

## Features

- Interactive input: asks how many numbers you want to enter, then reads each one
- Calculates **sum**, **average**, **largest** and **smallest** values
- Prints the numbers **sorted in ascending order**
- Supports decimal numbers (uses `double`)
- Neatly aligned output, formatted to 2 decimal places
- Handles an empty list (`n <= 0`) gracefully

## Requirements

- Java Development Kit (JDK) 8 or newer

Check your installation:

```bash
java -version
javac -version
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/<your-repo>.git
cd <your-repo>
```

### 2. Compile

```bash
javac ArrayStats.java
```

### 3. Run

```bash
java ArrayStats
```

## Example

```
How many numbers? 5
Enter number 1: 12.5
Enter number 2: 3
Enter number 3: 47.25
Enter number 4: 8
Enter number 5: 19
Sum:            89.75
Average:        17.95
Largest:        47.25
Smallest:        3.00
Sorted:
      3.00
      8.00
     12.50
     19.00
     47.25
```

If you enter `0` or a negative count:

```
How many numbers? 0
The list is empty.
```

## How It Works

| Method | Description |
|--------|-------------|
| `sum(double[] a)` | Adds up all elements of the array |
| `average(double[] a)` | Returns the sum divided by the number of elements |
| `largest(double[] a)` | Finds the maximum value by scanning the array |
| `smallest(double[] a)` | Finds the minimum value by scanning the array |
| `main(String[] args)` | Handles user input, calls the helpers, and prints the results |

Sorting is done with `Arrays.sort()` from `java.util`, and output is formatted with `System.out.printf`.

## Project Structure

```
.
├── ArrayStats.java
└── README.md
```

## Known Limitations

- Non-numeric input will cause an `InputMismatchException`; input validation is not implemented.
- The array is sorted in place **after** the statistics are printed, so the original input order is not preserved.

## Possible Improvements

- Add input validation with retry on invalid entries
- Add median, mode and standard deviation
- Support reading numbers from a file or command-line arguments
- Add unit tests (e.g. with JUnit)

## License

This project is licensed under the MIT License. Feel free to change this to suit your needs.
