import java.util.Scanner;

public class Main {
    static double calculateSGPA(double totalWeightedPoints, double sumOfCredits) {
        return totalWeightedPoints / sumOfCredits;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of subjects: ");
        int subjects = scanner.nextInt();

        if (subjects <= 0) {
            System.out.println("Number of subjects must be greater than zero.");
            scanner.close();
            return;
        }

        double totalWeightedPoints = 0.0;
        double sumOfCredits = 0.0;

        for (int i = 1; i <= subjects; i++) {
            double credit;
            while (true) {
                System.out.print("Enter the credit for subject " + i + ": ");
                credit = scanner.nextDouble();
                if (credit > 0) {
                    break;
                }
                System.out.println("Credit must be greater than zero.");
            }

            double gradePoint;
            while (true) {
                System.out.print("Enter the grade point for subject " + i + ": ");
                gradePoint = scanner.nextDouble();
                if (gradePoint >= 0 && gradePoint <= 10) {
                    break;
                }
                System.out.println("Grade point must be between 0 and 10.");
            }

            totalWeightedPoints += (credit * gradePoint);
            sumOfCredits += credit;
        }

        double sgpa = calculateSGPA(totalWeightedPoints, sumOfCredits);
        System.out.printf("SGPA: %.2f%n", sgpa);
        scanner.close();
    }
}