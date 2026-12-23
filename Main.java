import java.util.*;

/**
 * CodeAlpha Task 1: Student Grade Tracker
 * Run: javac Main.java && java Main
 */
public class Main {
    static class Student {
        String name;
        String rollNo;
        List<Double> marks = new ArrayList<>();

        Student(String name, String rollNo, List<Double> marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks.addAll(marks);
        }

        double average() {
            return marks.stream().mapToDouble(Double::doubleValue).average().orElse(0);
        }
        double highest() {
            return marks.stream().mapToDouble(Double::doubleValue).max().orElse(0);
        }
        double lowest() {
            return marks.stream().mapToDouble(Double::doubleValue).min().orElse(0);
        }
        String grade() {
            double avg = average();
            if (avg >= 90) return "A+";
            if (avg >= 80) return "A";
            if (avg >= 70) return "B";
            if (avg >= 60) return "C";
            if (avg >= 50) return "D";
            return "F";
        }
    }

    static Scanner sc = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();

    static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
    static double readMark(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value >= 0 && value <= 100) return value;
                System.out.println("Enter a mark from 0 to 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static void addStudent() {
        String name = readText("Student name: ");
        String roll = readText("Roll number: ");
        if (students.stream().anyMatch(s -> s.rollNo.equalsIgnoreCase(roll))) {
            System.out.println("That roll number already exists.");
            return;
        }
        int count;
        try {
            count = Integer.parseInt(readText("Number of subjects: "));
            if (count <= 0 || count > 20) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("Enter a subject count between 1 and 20.");
            return;
        }
        List<Double> marks = new ArrayList<>();
        for (int i = 1; i <= count; i++) marks.add(readMark("Marks for subject " + i + ": "));
        students.add(new Student(name, roll, marks));
        System.out.println("Student added successfully.");
    }

    static void showReport() {
        if (students.isEmpty()) {
            System.out.println("No student records yet.");
            return;
        }
        System.out.println("\n---------------- STUDENT REPORT ----------------");
        System.out.printf("%-18s %-12s %-9s %-9s %-9s %-7s%n",
                "Name", "Roll No", "Average", "Highest", "Lowest", "Grade");
        for (Student s : students) {
            System.out.printf("%-18s %-12s %-9.2f %-9.2f %-9.2f %-7s%n",
                    s.name, s.rollNo, s.average(), s.highest(), s.lowest(), s.grade());
        }
        System.out.println("-------------------------------------------------");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== STUDENT GRADE TRACKER ===");
            System.out.println("1. Add student");
            System.out.println("2. View summary report");
            System.out.println("3. Search student by roll number");
            System.out.println("4. Exit");
            String choice = readText("Choose: ");
            switch (choice) {
                case "1": addStudent(); break;
                case "2": showReport(); break;
                case "3":
                    String roll = readText("Enter roll number: ");
                    students.stream().filter(s -> s.rollNo.equalsIgnoreCase(roll))
                            .findFirst().ifPresentOrElse(
                                    s -> System.out.printf("%s | Average: %.2f | Grade: %s%n",
                                            s.name, s.average(), s.grade()),
                                    () -> System.out.println("Student not found."));
                    break;
                case "4": System.out.println("Thank you."); return;
                default: System.out.println("Invalid option.");
            }
        }
    }
}
