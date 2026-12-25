/**
 * Day 4 — Five Conditional and Loop Exercises with Self-Tests (Java).
 * Challenge 22: Zoho Coding / Hiring Challenges (Domain 2)
 */
public class Day4ConditionalsLoops {

    // Ex 1: Palindrome integer check (no string conversion)
    public static boolean isPalindrome(int n) {
        if (n < 0) return false;
        int original = n, reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + (n % 10);
            n /= 10;
        }
        return original == reversed;
    }

    // Ex 2: Fibonacci nth term (iterative loop)
    public static long fibonacci(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }

    // Ex 3: Armstrong number check (for 3-digit or general k-digit numbers)
    public static boolean isArmstrong(int n) {
        if (n < 0) return false;
        int digits = String.valueOf(n).length();
        int temp = n, sum = 0;
        while (temp > 0) {
            int d = temp % 10;
            sum += (int) Math.pow(d, digits);
            temp /= 10;
        }
        return sum == n;
    }

    // Ex 4: Count vowels in a string (loop + switch conditional)
    public static int countVowels(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            switch (Character.toLowerCase(s.charAt(i))) {
                case 'a', 'e', 'i', 'o', 'u' -> count++;
                default -> { }
            }
        }
        return count;
    }

    // Ex 5: Greatest Common Divisor using Euclidean loop
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println("==============================================================");
        System.out.println("DAY 4 - 5 JAVA CONDITIONAL & LOOP EXERCISES (SELF-TEST)");
        System.out.println("==============================================================");

        int passed = 0;
        int total = 5;

        boolean t1 = isPalindrome(12321) && !isPalindrome(12345) && !isPalindrome(-121);
        System.out.printf("  [%s] Ex1 Palindrome Integer (12321 -> %b)%n", t1 ? "PASS" : "FAIL", isPalindrome(12321));
        if (t1) passed++;

        boolean t2 = fibonacci(0) == 0 && fibonacci(1) == 1 && fibonacci(10) == 55;
        System.out.printf("  [%s] Ex2 Iterative Fibonacci (F(10) -> %d)%n", t2 ? "PASS" : "FAIL", fibonacci(10));
        if (t2) passed++;

        boolean t3 = isArmstrong(153) && isArmstrong(9474) && !isArmstrong(123);
        System.out.printf("  [%s] Ex3 Armstrong Number (153 -> %b, 9474 -> %b)%n", t3 ? "PASS" : "FAIL", isArmstrong(153), isArmstrong(9474));
        if (t3) passed++;

        boolean t4 = countVowels("Zoho Hiring Challenge") == 7 && countVowels("rhythm") == 0;
        System.out.printf("  [%s] Ex4 Vowel Counter (\"Zoho Hiring Challenge\" -> %d)%n", t4 ? "PASS" : "FAIL", countVowels("Zoho Hiring Challenge"));
        if (t4) passed++;

        boolean t5 = gcd(48, 18) == 6 && gcd(100, 25) == 25;
        System.out.printf("  [%s] Ex5 Euclidean GCD (gcd(48, 18) -> %d)%n", t5 ? "PASS" : "FAIL", gcd(48, 18));
        if (t5) passed++;

        System.out.println("--------------------------------------------------------------");
        System.out.printf("SUMMARY: %d/%d Java exercises PASSED.%n", passed, total);
        if (passed != total) {
            System.exit(1);
        }
    }
}
