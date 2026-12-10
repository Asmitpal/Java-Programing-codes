// Write a java program to find the largest of three numbers using nested if-else.
public class Largest_of_three {
    
    public static void main(String[] args) {
        int num1 = 10, num2 = 20, num3 = 15;

        if (num1 >= num2) {
            if (num1 >= num3) {
                System.out.println(num1 + " is the largest number.");
            } else {
                System.out.println(num3 + " is the largest number.");
            }
        } else {
            if (num2 >= num3) {
                System.out.println(num2 + " is the largest number.");
            } else {
                System.out.println(num3 + " is the largest number.");
            }
        }
    }
}