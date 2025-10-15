package basics;

import java.util.Scanner;

public class BinaryAddition {


    static String addBinary(String firstNumber, String secondNumber) {

        System.out.println("You entered " + firstNumber + " , " + secondNumber);
        int firstNum = Integer.parseInt(firstNumber, 2); //2 is telling its a binary
        /*
        If x = "1011" and you call Integer.parseInt(x, 2):
        Java interprets "1011" as a binary number.

         Binary 1011 = decimal 11.

        So num1 will be 11.
         */
        int secondNum = Integer.parseInt(secondNumber, 2);


        int sum = firstNum + secondNum;
        System.out.println("In Decimal numbers are " + firstNum + " , " + secondNum + " sum is " + sum);

        String sumOfBinary = Integer.toBinaryString(sum);
        return sumOfBinary;

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Binary numbers addition program ");
        String firstNumber = scanner.next();
        String secondNumber = scanner.next();


        String result = addBinary(firstNumber, secondNumber);
        System.out.println("Sum of " + firstNumber + " and " + secondNumber + " is "
                + result);
    }
}
