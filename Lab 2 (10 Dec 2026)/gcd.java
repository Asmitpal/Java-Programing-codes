//Write a Java program to find the GCD of two numbers using while loop.
public class gcd {
    public static void main(String[] args) {
        int num1 = 48;
        int num2 = 18; 

        while (num1 != num2) {
            if (num1 > num2) {
                num1 -= num2;
            } else {
                num2 -= num1;
            }
        }

        System.out.println("GCD is: " + num1);
    }
}