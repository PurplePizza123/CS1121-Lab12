import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Class description.
 *
 * @author Callum Stoy <cstoy@mtu.edu>
 * @author Ian Mulcahy <iamulcah@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Plays a game of rock paper scissors vs the computer.
     * Repeats if a tie or incorrect input
     *      
     * @return true if the user wins, false if they lose.
     */
    public boolean rockPaperScissors() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        ArrayList<String> choices = new ArrayList<String>();
        choices.add("rock");
        choices.add("paper");
        choices.add("scissors");

        while (true) { 
            System.out.println("Choose Rock, Paper, or Scissors");
            String userChoice = scanner.nextLine().toLowerCase();

            if(!choices.contains(userChoice)) {
                System.out.println("WRONG NOT A CHOICE STOP");
                continue;
            }

            String computerChoice;
            int computerNumber = random.nextInt(3);
            computerChoice = choices.get(computerNumber);

            System.out.println("Computer chose: " + computerChoice);

            if(userChoice.equals(computerChoice)) {
                System.out.println("Tie! Try again.");
                continue;
            }

            return ((userChoice.equals("rock") && computerChoice.equals("scissors")) || (userChoice.equals("scissors") && computerChoice.equals("paper")) || (userChoice.equals("paper") && computerChoice.equals("rock")));

        }
    }
    
    /**
     * Creates the game, runs it, then prints whether the user won or lost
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
