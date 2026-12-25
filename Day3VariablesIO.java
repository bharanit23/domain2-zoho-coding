/**
 * Day 3 — Variables, Data Types & Formatted Input/Output Practice (Java).
 * Challenge 22: Zoho Coding / Hiring Challenges (Domain 2)
 */
public class Day3VariablesIO {
    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("DAY 3 - JAVA VARIABLES, DATA TYPES & FORMATTED I/O");
        System.out.println("==============================================================");

        // Task 1: Primitive and reference variables
        String applicant = "Sample Developer";
        int problemsSolved = 5;
        double accuracyPct = 94.5;
        char grade = 'A';
        boolean readyForWeek2 = true;

        System.out.println("[Task 1] Primitive & Reference Types");
        System.out.printf("  applicant     = %s (String)%n", applicant);
        System.out.printf("  problemsSolved= %d (int)%n", problemsSolved);
        System.out.printf("  accuracyPct   = %.2f%% (double)%n", accuracyPct);
        System.out.printf("  grade         = '%c' (char)%n", grade);
        System.out.printf("  readyForWeek2 = %b (boolean)%n", readyForWeek2);

        // Task 2: Explicit vs implicit type casting
        int totalMarks = 472;
        int maxMarks = 500;
        double percentage = ((double) totalMarks / maxMarks) * 100.0;
        int rounded = (int) Math.round(percentage);
        System.out.println("\n[Task 2] Type Casting & Precision");
        System.out.printf("  Raw ratio (int cast to double): %d/%d = %.2f%%%n", totalMarks, maxMarks, percentage);
        System.out.printf("  Rounded integer score         : %d%%%n", rounded);

        // Task 3: Formatted table output simulating I/O summary
        System.out.println("\n[Task 3] Formatted Baseline Record");
        System.out.println("  +-------------------+----------+");
        System.out.println("  | Metric            | Value    |");
        System.out.println("  +-------------------+----------+");
        System.out.printf("  | %-17s | %8d |%n", "Days Practised", 5);
        System.out.printf("  | %-17s | %8d |%n", "Programs Compiled", 2);
        System.out.printf("  | %-17s | %7.1f%% |%n", "Test Pass Rate", 100.0);
        System.out.println("  +-------------------+----------+");
        System.out.println("==============================================================");
    }
}
