import java.util.Scanner;
public class ReportCardApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int[] marks = new int[5];
        String[] subjects = {"Math", "Science", "English", "History", "Computer"};

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for " + subjects[i] + ": ");
            marks[i] = sc.nextInt();
        }

        Student s = new Student(name, marks);
        s.displayReport();
    }
}