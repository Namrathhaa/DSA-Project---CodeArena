import java.util.*;
import java.security.MessageDigest;

public class CodeArena {

    static Scanner sc = new Scanner(System.in);

    static HashSet<String> solved = new HashSet<>();
    static HashMap<String, Integer> scores = new HashMap<>();
    static HashMap<String, Integer> verdicts = new HashMap<>();
    static HashSet<String> submissions = new HashSet<>();

    // SHA-256 Hashing
    static String getHash(String code) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(code.getBytes());

        StringBuilder sb = new StringBuilder();

        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }

        return sb.toString();
    }

    // Two Sum Problem
    static boolean twoSum(int[] arr, int target) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(target - num)) {
                return true;
            }
            set.add(num);
        }

        return false;
    }

    // Fibonacci using Memoisation
    static int fibonacci(int n, int[] dp) {
        if (n <= 1)
            return n;

        if (dp[n] != -1)
            return dp[n];

        return dp[n] = fibonacci(n - 1, dp)
                     + fibonacci(n - 2, dp);
    }

    // Submit Solution
    static void submitSolution() throws Exception {

        System.out.print("Enter username: ");
        String user = sc.next();

        System.out.println("Select Problem:");
        System.out.println("1. Two Sum");
        System.out.println("2. Fibonacci");

        int choice = sc.nextInt();

        System.out.print("Enter your code/submission: ");
        sc.nextLine();
        String code = sc.nextLine();

        String hash = getHash(choice + code);

        if (submissions.contains(hash)) {
            System.out.println("Duplicate Submission!");
            return;
        }

        submissions.add(hash);

        boolean accepted = false;

        if (choice == 1) {
            int[] arr = {2, 7, 11, 15};
            accepted = twoSum(arr, 9);
        }
        else if (choice == 2) {
            int[] dp = new int[10];
            Arrays.fill(dp, -1);
            accepted = fibonacci(5, dp) == 5;
        }

        String verdict = accepted ? "ACCEPTED" : "WRONG ANSWER";

        System.out.println("Verdict: " + verdict);

        verdicts.put(verdict,
            verdicts.getOrDefault(verdict, 0) + 1);

        if (accepted) {
            String problem = user + "-" + choice;

            if (solved.add(problem)) {
                scores.put(user,
                    scores.getOrDefault(user, 0) + 10);
            }
        }
    }

    // Display Leaderboard
    static void leaderboard() {

        System.out.println("\n===== LEADERBOARD =====");

        ArrayList<String> users =
            new ArrayList<>(scores.keySet());

        users.sort((a, b) ->
            scores.get(b) - scores.get(a));

        for (String user : users) {
            System.out.println(user + " : "
                + scores.get(user) + " points");
        }
    }

    // Main Menu
    public static void main(String[] args) throws Exception {

        int choice;

        do {
            System.out.println("\n===== CODEARENA =====");
            System.out.println("1. View Problems");
            System.out.println("2. Submit Solution");
            System.out.println("3. View Leaderboard");
            System.out.println("4. View Verdict Statistics");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Problems:");
                    System.out.println("1. Two Sum");
                    System.out.println("2. Fibonacci");
                    break;

                case 2:
                    submitSolution();
                    break;

                case 3:
                    leaderboard();
                break;

                case 4:
                    System.out.println("\nVerdict Statistics:");
                    System.out.println(verdicts);
                    break;

                case 5:
                    System.out.println("Thank you for using CodeArena!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }
}
