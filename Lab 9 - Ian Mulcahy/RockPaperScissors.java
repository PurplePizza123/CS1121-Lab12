import java.util.*;

/**
 * A rock/paper/scissors game where the user plays the computer.
 *
 * @author Ian Mulcahy <iamulcah@mtu.edu>
 * @author Callum Stoy <cstoy@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Plays a game of rock paper scissors vs the computer.
     * Repeats if a tie or incorrect input
     *
     * @return true if the user wins, false if the user loses.
     */
    public boolean rockPaperScissors() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean riggedMode = true;

        ArrayList<String> choices = new ArrayList<String>();
        choices.add("rock");
        choices.add("paper");
        choices.add("scissors");

//        String gamesString = scanner.nextLine();
//        System.out.println(gamesString);
//
//        int games = Integer.parseInt(gamesString);

        while (true) {
            System.out.println("Choose Rock, Paper, or Scissors: ");
            String userChoice = scanner.nextLine().toLowerCase();

            if (!choices.contains(userChoice)) {
                System.out.println("You're stupid. That's not rock, paper, or scissors, try again >:( ");
                continue;
            }

            String computerChoice;
            if (riggedMode) {
                if (userChoice.equals("rock")) {
                    computerChoice = "paper";
                } else if (userChoice.equals("paper")) {
                    computerChoice = "scissors";
                } else {
                    computerChoice = "rock";
                }
            } else {
                int computerNumber = random.nextInt(3);
                computerChoice = choices.get(computerNumber);
            }

            System.out.println("Computer chose: " + computerChoice);

            if (userChoice.equals(computerChoice)) {
                System.out.println("It's a tie, try again!");
                continue;
            }

            return (userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                    (userChoice.equals("scissors") && computerChoice.equals("paper")) ||
                    (userChoice.equals("paper") && computerChoice.equals("rock"));
        }
    }
    
    /**
     * Creates the game, runs it, and prints if the user won or lost
     *
     * @param args unused.
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
