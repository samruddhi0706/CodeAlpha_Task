import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 * StudentGradeTracker.java
 * Console-based student grade tracker using ArrayList.
 *
 * Features:
 * - Add / remove students
 * - Add grades for students
 * - View a student's summary (avg, highest, lowest)
 * - View all students summary
 * - Calculate overall average, highest, lowest across all students
 */
public class StudentGradeTracker 
{

    static class Student 
    {
        private String name;
        private final ArrayList<Double> grades = new ArrayList<>();

        public Student(String name) 
        {
            this.name = name.trim();
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name.trim(); }

        public void addGrade(double g) { grades.add(g); }

        public boolean removeGradeAt(int idx) 
        {
            if (idx >= 0 && idx < grades.size()) 
            {
                grades.remove(idx);
                return true;
            }
            return false;
        }

        public ArrayList<Double> getGrades() { return grades; }

        public double average() 
        {
            if (grades.isEmpty()) return Double.NaN;
            double sum = 0.0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        public double highest() 
        {
            if (grades.isEmpty()) return Double.NaN;
            double max = Double.NEGATIVE_INFINITY;
            for (double g : grades) if (g > max) max = g;
            return max;
        }

        public double lowest() 
        {
            if (grades.isEmpty()) return Double.NaN;

            double min = Double.POSITIVE_INFINITY;

            for (double g : grades) if (g < min) min = g;
            return min;
        }

        @Override
        public String toString() 
        {
            StringBuilder sb = new StringBuilder();
            sb.append(name).append(" -> Grades: ");

            if (grades.isEmpty()) sb.append("No grades");
            else sb.append(grades);

            return sb.toString();
        }
    }

    private final ArrayList<Student> students = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) 
    {
        new StudentGradeTracker().run();
    }

    private void run() 
    {
        printWelcome();
        boolean running = true;

        while (running) 
        {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) 
            {
                case "1" -> addStudent();
                case "2" -> removeStudent();
                case "3" -> addGradeToStudent();
                case "4" -> removeGradeFromStudent();
                case "5" -> showStudentSummary();
                case "6" -> showAllSummaries();
                case "7" -> showOverallStats();
                case "8" -> listAllStudents();
                case "9" -> running = false;
                default     -> System.out.println("Invalid option. Enter number 1-9.");
            }

        }
        System.out.println("Goodbye!");
    }

    private void printWelcome() 
    {
        System.out.println("=== Student Grade Tracker ===");
        System.out.println("Manage students and their grades, view averages, highest and lowest scores.");
    }

    private void printMenu() 
    {
        System.out.println("\nMenu:");
        System.out.println("1. Add student");
        System.out.println("2. Remove student");
        System.out.println("3. Add grade to student");
        System.out.println("4. Remove grade from student");
        System.out.println("5. Show student summary (avg/high/low)");
        System.out.println("6. Show all students summary");
        System.out.println("7. Show overall statistics (global avg / highest / lowest)");
        System.out.println("8. List all students (with grades)");
        System.out.println("9. Exit");
        System.out.print("Choose an option (1-9): ");
    }

    private void addStudent() 
    {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) 
        {
            System.out.println("Name cannot be empty.");
            return;
        }

        students.add(new Student(name));
        System.out.println("Student added: " + name);
    }

    private void removeStudent() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students to remove.");
            return;
        }

        listStudentsWithIndex();
        System.out.print("Enter index of student to remove: ");
        Integer idx = readInt();

        if (idx == null) return;

        if (idx >= 0 && idx < students.size()) 
        {
            Student removed = students.remove((int) idx);
            System.out.println("Removed student: " + removed.getName());
        } 
        
        else 
        {
            System.out.println("Index out of range.");
        }

    }

    private void addGradeToStudent() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students. Add a student first.");
            return;
        }

        listStudentsWithIndex();
        System.out.print("Choose student index to add grade to: ");
        Integer idx = readInt();

        if (idx == null) return;
        if (idx < 0 || idx >= students.size()) 
        {
            System.out.println("Index out of range.");
            return;
        }

        System.out.print("Enter grade (0-100): ");
        Double g = readDouble();

        if (g == null) return;
        if (g < 0 || g > 100) 
        {
            System.out.println("Invalid grade range. Must be 0-100.");
            return;
        }

        students.get(idx).addGrade(g);
        System.out.println("Added grade " + g + " to " + students.get(idx).getName());

    }

    private void removeGradeFromStudent() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students.");
            return;
        }

        listStudentsWithIndex();
        System.out.print("Choose student index: ");
        Integer sIdx = readInt();

        if (sIdx == null) return;

        if (sIdx < 0 || sIdx >= students.size()) 
        {
            System.out.println("Student index out of range.");
            return;
        }

        Student s = students.get(sIdx);

        if (s.getGrades().isEmpty()) 
        {
            System.out.println("That student has no grades.");
            return;
        }

        System.out.println("Grades:");
        for (int i = 0; i < s.getGrades().size(); i++) 
        {
            System.out.println(i + ": " + s.getGrades().get(i));
        }

        System.out.print("Enter grade index to remove: ");
        Integer gIdx = readInt();
        if (gIdx == null) return;

        if (s.removeGradeAt(gIdx)) System.out.println("Grade removed.");
        else System.out.println("Grade index invalid.");
    }

    private void showStudentSummary() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students.");
            return;
        }

        listStudentsWithIndex();
        System.out.print("Choose student index to view summary: ");
        Integer idx = readInt();
        if (idx == null) return;

        if (idx < 0 || idx >= students.size()) 
        {
            System.out.println("Index out of range.");
            return;
        }

        Student s = students.get(idx);
        System.out.println("\n---- Summary for " + s.getName() + " ----");

        if (s.getGrades().isEmpty()) 
        {
            System.out.println("No grades recorded.");
        } 
        else 
        {
            System.out.println("Grades: " + s.getGrades());
            System.out.printf("Average: %.2f%n", s.average());
            System.out.printf("Highest: %.2f%n", s.highest());
            System.out.printf("Lowest : %.2f%n", s.lowest());
        }

    }

    private void showAllSummaries() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students.");
            return;
        }

        System.out.println("\n=== All Students Summary ===");

        for (Student s : students) 
        {
            System.out.println("\nStudent: " + s.getName());

            if (s.getGrades().isEmpty()) 
            {
                System.out.println("  No grades.");
            } 

            else {
                System.out.println("  Grades : " + s.getGrades());
                System.out.printf("  Avg    : %.2f%n", s.average());
                System.out.printf("  Highest: %.2f%n", s.highest());
                System.out.printf("  Lowest : %.2f%n", s.lowest());
            }

        }
    }

    private void showOverallStats() 
    {
        ArrayList<Double> all = new ArrayList<>();
        for (Student s : students) all.addAll(s.getGrades());

        if (all.isEmpty()) 
        {
            System.out.println("No grades recorded anywhere.");
            return;
        }

        double sum = 0.0;
        double max = Double.NEGATIVE_INFINITY;
        double min = Double.POSITIVE_INFINITY;

        for (double g : all) 
        {
            sum += g;
            if (g > max) max = g;
            if (g < min) min = g;
        }

        double avg = sum / all.size();

        System.out.println("\n=== Overall Statistics ===");
        System.out.printf("Total students : %d%n", students.size());
        System.out.printf("Total grades   : %d%n", all.size());
        System.out.printf("Global average : %.2f%n", avg);
        System.out.printf("Global highest : %.2f%n", max);
        System.out.printf("Global lowest  : %.2f%n", min);

        // Which student has the highest single grade / lowest single grade
        Student highestOwner = students.stream()
                .filter(s -> !s.getGrades().isEmpty())
                .max(Comparator.comparingDouble(Student::highest))
                .orElse(null);

        Student lowestOwner = students.stream()
                .filter(s -> !s.getGrades().isEmpty())
                .min(Comparator.comparingDouble(Student::lowest))
                .orElse(null);

        if (highestOwner != null) 
        {
            System.out.printf("Student with top grade: %s (%.2f)%n", highestOwner.getName(), highestOwner.highest());
        }

        if (lowestOwner != null) 
        {
            System.out.printf("Student with lowest grade: %s (%.2f)%n", lowestOwner.getName(), lowestOwner.lowest());
        }
    }

    private void listAllStudents() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students.");
            return;
        }
        System.out.println("\nStudents:");

        for (Student s : students) 
        {
            System.out.println(" - " + s);
        }
    }

    private void listStudentsWithIndex() 
    {
        System.out.println("Students:");
        for (int i = 0; i < students.size(); i++) 
        {
            System.out.println(i + ": " + students.get(i).getName());
        }
    }

    // safe integer read, returns null if input is invalid
    private Integer readInt() {
        String line = sc.nextLine().trim();
        try 
        {
            return Integer.parseInt(line);

        } catch (NumberFormatException e) 
        {
            System.out.println("Invalid number input.");
            return null;
        }
    }

    // safe double read, returns null if invalid
    private Double readDouble() 
    {
        String line = sc.nextLine().trim();
        try 
        {
            return Double.parseDouble(line);

        } catch (NumberFormatException e) 
        {
            System.out.println("Invalid decimal number.");
            return null;
        }
    }
}
