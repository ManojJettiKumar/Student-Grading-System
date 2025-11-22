import java.util.*; 

class Student {
    String name;
    int[] marks = new int[5];
    int total;
    double percentage;
    String grade;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
        calculate();
    }

    void calculate() {
        total = Arrays.stream(marks).sum();
        percentage = total / 5.0;

        if (percentage >= 90) grade = "A";
        else if (percentage >= 75) grade = "B";
        else if (percentage >= 60) grade = "C";
        else if (percentage >= 40) grade = "D";
        else grade = "F";
    }

    void displayReport() {
        System.out.println("\n📄 Report Card for " + name);
        System.out.println("Marks: " + Arrays.toString(marks));
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
    }
}
