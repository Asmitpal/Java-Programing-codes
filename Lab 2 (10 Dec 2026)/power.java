//Write a Java program to calculate the power of a number without using Math.pow() using while loop.
public class power {
    public static void main(String[] args) {
        int base = 2;
        int exponent = 3;
        int result = 1;
        int count = 0;

        while (count < exponent) {
            result *= base;
            count++;
        }

        System.out.println(base + " raised to the power of " + exponent + " is: " + result);
    }
}