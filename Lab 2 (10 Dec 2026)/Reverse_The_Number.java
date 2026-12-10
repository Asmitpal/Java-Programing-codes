//Write a Java program to reverse a given number.
public class Reverse_The_Number {
    public static void main(String[] args) {
        int number = 12345; // Example input, you can change this value to test different numbers
        int reversedNumber = 0;

        while (number != 0) {
            int digit = number % 10; // Get the last digit
            reversedNumber = reversedNumber * 10 + digit; // Append the digit to the reversed number
            number /= 10; // Remove the last digit from the original number
        }

        System.out.println("Reversed Number: " + reversedNumber);
    }
}