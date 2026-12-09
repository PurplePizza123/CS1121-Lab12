import java.util.Scanner;

/**
 * The first problem for the week 9 lab.
 *
 * @author Ian Mulcahy <iamulcah@mtu.edu>
 */
public class Problem1 {

    /**
     * Given a word, prints some stats about it.
     *
     * @param input the input word
     */
    public static void wordStats(String input) {
        for (int i = 0; i < input.length(); i++) {
            double percentOfWord = (i + 1) / (double) input.length();
            String suffix = (i == 0 ? "st" : i == 1 ? "nd" : i == 2 ? "rd": "th");
            System.out.printf("The %d%s character that is %.2f of the way through %s is %c\n",
                i + 1, suffix, percentOfWord, input, input.charAt(i));
        }
    }

    /**
     * The main method for the program.
     *
     * @param args unused optional arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        wordStats(word);
        scanner.close();
    }
}
