import java.util.Scanner;

public class Practical1BLottery {
    public static void main(String[] args) {
        // Generate a random two-digit lottery number (10–99)
        int lottery = (int)(Math.random() * 90) + 10;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your two-digit lottery number: ");
        int guess = sc.nextInt();

        // Extract digits
        int lotteryDigit1 = lottery / 10;
        int lotteryDigit2 = lottery % 10;

        int guessDigit1 = guess / 10;
        int guessDigit2 = guess % 10;

        System.out.println("The lottery number is: " + lottery);

        // Check the conditions
        if (guess == lottery) {
            System.out.println("Exact match! You win $10,000");
        } else if (guessDigit1 == lotteryDigit2 && guessDigit2 == lotteryDigit1) {
            System.out.println("Match all digits! You win $3,000");
        } else if (guessDigit1 == lotteryDigit1 || guessDigit1 == lotteryDigit2 ||
                   guessDigit2 == lotteryDigit1 || guessDigit2 == lotteryDigit2) {
            System.out.println("Match one digit! You win $1,000");
        } else {
            System.out.println("Sorry, no match.");
        }

        sc.close();
    }
}
