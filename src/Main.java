import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String playAgain = "Y";
        while (playAgain.equalsIgnoreCase("Y")) {
            String playerA = "";
            String playerB = "";
            while (true) {
                System.out.print("Player A, enter your move (R, P, or S): ");
                playerA = sc.nextLine();
                if (playerA.equalsIgnoreCase("R") || playerA.equalsIgnoreCase("P") || playerA.equalsIgnoreCase("S")) break;
                System.out.println("Invalid move. Try again.");
            }
            while (true) {
                System.out.print("Player B, enter your move (R, P, or S): ");
                playerB = sc.nextLine();
                if (playerB.equalsIgnoreCase("R") || playerB.equalsIgnoreCase("P") || playerB.equalsIgnoreCase("S")) break;
                System.out.println("Invalid move. Try again.");
            }
            if (playerA.equalsIgnoreCase(playerB)) {
                System.out.println("It's a tie!");
            } else if (playerA.equalsIgnoreCase("R") && playerB.equalsIgnoreCase("S")) {
                System.out.println("Rock breaks Scissors. Player A wins!");
            } else if (playerA.equalsIgnoreCase("S") && playerB.equalsIgnoreCase("P")) {
                System.out.println("Scissors cuts Paper. Player A wins!");
            } else if (playerA.equalsIgnoreCase("P") && playerB.equalsIgnoreCase("R")) {
                System.out.println("Paper covers Rock. Player A wins!");
            } else if (playerB.equalsIgnoreCase("R") && playerA.equalsIgnoreCase("S")) {
                System.out.println("Rock breaks Scissors. Player B wins!");
            } else if (playerB.equalsIgnoreCase("S") && playerA.equalsIgnoreCase("P")) {
                System.out.println("Scissors cuts Paper. Player B wins!");
            } else if (playerB.equalsIgnoreCase("P") && playerA.equalsIgnoreCase("R")) {
                System.out.println("Paper covers Rock. Player B wins!");
            }
            System.out.print("Play again? (Y/N): ");
            playAgain = sc.nextLine();
        }
        sc.close();
    }
}
