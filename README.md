# Binary Addition in Java

A simple Java program that performs **binary addition** of two numbers entered by the user. The program demonstrates how to:

1. Convert binary strings to decimal integers.
2. Add the numbers in decimal.
3. Convert the result back to binary.

---

## Features

- Takes **two binary numbers as input** from the user.
- Converts them to decimal, calculates the sum, and returns the sum in binary.
- Prints helpful messages explaining the conversion process.
- Beginner-friendly, with step-by-step explanations in comments.

---

## Code Overview

The main logic is in the `addBinary` method:

```java
int firstNum = Integer.parseInt(firstNumber, 2);
int secondNum = Integer.parseInt(secondNumber, 2);
int sum = firstNum + secondNum;
String sumOfBinary = Integer.toBinaryString(sum);
Integer.parseInt(firstNumber, 2) converts a binary string to a decimal integer.

Integer.toBinaryString(sum) converts the sum back to a binary string.

Example Usage
Input:


Enter first binary number: 1010
Enter second binary number: 1101


Output:
You entered 1010 , 1101
In Decimal numbers are 10 , 13 sum is 23
Sum of 1010 and 1101 is 10111
How to Run
Save the code as BinaryAddition.java.

Open a terminal and navigate to the folder containing the file.

Compile the program:

bash
Copy code
javac BinaryAddition.java
Run the program:



java BinaryAddition
Enter two binary numbers when prompted.

Author
 Name : Ranjith D S

GitHub: ranjith-dsr
