import java.util.Scanner;
import java.util.TreeMap;
import java.util.Map;

class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

public class Pract3B_CollegeSystem {
    public static void main(String[] args) {
        TreeMap<String, Integer> students = new TreeMap<>();
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();
            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                if (marks < 0 || marks > 100)
                    throw new InvalidMarksException("Marks must be between 0 and 100!");
                students.put(name, marks);
            } catch (InvalidMarksException e) {
                System.out.println(e.getMessage());
            }

            System.out.print("Add more students? (yes/no): ");
            choice = sc.nextLine();
        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nStudents in sorted order:");
        students.forEach((k, v) -> System.out.println(k + " : " + v));

        // Finding top scorer
        String topStudent = "";
        int topMarks = -1;
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            if (entry.getValue() > topMarks) {
                topMarks = entry.getValue();
                topStudent = entry.getKey();
            }
        }
        System.out.println("Top Scorer: " + topStudent + " with " + topMarks + " marks.");
        sc.close();
    }
}
