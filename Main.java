import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExamService examService = new ExamService();

        while (true) {
            System.out.println("\n===== UNIVERSITY EXAM SYSTEM =====");
            System.out.println("1. Add Teacher");
            System.out.println("2. Add Course");
            System.out.println("3. Register Student");
            System.out.println("4. Create Question Paper");
            System.out.println("5. Attend Exam");
            System.out.println("6. View Scores");
            System.out.println("7. Exit");
            System.out.println("=================================");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    examService.addTeacher();
                    break;
                case 2:
                    examService.addCourse();
                    break;
                case 3:
                    examService.registerStudent();
                    break;
                case 4:
                    examService.createQuestionPaper();
                    break;
                case 5:
                    examService.attendExam();
                    break;
                case 6:
                    examService.viewScores();
                    break;
                case 7:
                    System.out.println("Thank you for using University Exam System!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
