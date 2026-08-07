import java.util.Scanner;

public class GradeManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter marks for Subject 1: ");
        double m1 = scanner.nextDouble();
        
        System.out.print("Enter marks for Subject 2: ");
        double m2 = scanner.nextDouble();
        
        System.out.print("Enter marks for Subject 3: ");
        double m3 = scanner.nextDouble();
        
        double average = (m1 + m2 + m3) / 3;
        String grade = "";
        
        if (average >= 90) {
            grade = "A";
        } else if (average >= 75) {
            grade = "B";
        } else if (average >= 50) {
            grade = "C";
        } else {
            grade = "Fail";
        }
        
        System.out.println("\n--- Student Report ---");
        System.out.println("Name: " + name);
        System.out.println("Average Marks: " + String.format("%.2f", average));
        System.out.println("Grade: " + grade);
        scanner.close();
    }
}
