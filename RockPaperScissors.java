import java.util.*;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        String[] choices = {"rock", "paper", "scissors"};

        int userScore = 0;
        int computerScore = 0;
        int totalDraws = 0;
        int rounds = 0;

        System.out.println("Hello! Welcome to Rock, Paper, Scissors game");
        System.out.println("Please type Rock, Paper, Scissors."+ "\n"+ "Type exit to quit");

        while (userScore < 3 && computerScore < 3 && rounds < 5) {

            System.out.print("\nRound " + (rounds + 1) + "\n" + "Your move: ");
            String userMove = scanner.next().toLowerCase();


            if (userMove.equals("exit")) {
                System.out.println("Thanks for playing! ");
                break;
            }

            if (!userMove.equals("rock") && !userMove.equals("paper") && !userMove.equals("scissors")) {
                System.out.println("Invalid move. Try again.");
                continue;
            }
            String computerMove = choices[rand.nextInt(3)];
            System.out.println("Computer chose: " + computerMove);

            if (userMove.equals(computerMove)) {
                System.out.println("It's a draw!");
                totalDraws++;
            } 
            else if (
                (userMove.equals("rock") && computerMove.equals("scissors")) ||
                (userMove.equals("paper") && computerMove.equals("rock")) ||
                (userMove.equals("scissors") && computerMove.equals("paper"))
            ) {
                System.out.println("You win!");
                userScore++;
            } 
            else {
                System.out.println("You lose!");
                computerScore++;
            }
            rounds++;
            System.out.println("Score:" + "\n" + "You" + "\t" + "Computer" + "\t" + "Draws");
            System.out.println(userScore + "\t" + computerScore + "\t\t" + totalDraws);
        }
        // Final Results
        System.out.println("\nGame Over!");
        if (userScore > computerScore) {
            System.out.println("You are the overall winner!");
        } else if (computerScore > userScore) {
            System.out.println("Computer wins the match!");
        } else {
            System.out.println("It's a tie!");
        }
        scanner.close();
    }
}