//Write a Java program to calculate the grade of a student based on marks.
public class Grade_by_marks {
    
    public static void main(String[] args) {
        int marks = 85; // Example marks

        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 80) {
            System.out.println("Grade: B");
        } else if (marks >= 70) {
            System.out.println("Grade: C");
        } else if (marks >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}