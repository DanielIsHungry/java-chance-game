import java.util.Objects;
import java.util.Scanner;

public class chance {
    public static void main(String[] args) {
        int coinFlip = selectRandomInt(1, 2);
        int diceRoll = selectRandomInt(1, 6);
        int spinner = selectRandomInt(1, 4);
        Scanner scanner = new Scanner(System.in);


        System.out.println("*****WELCOME*****\nThis is a game of chance.\nLets see if you won...");
        System.out.println("What is your guess for the dice roll?");
        int userDiceGuess = scanner.nextInt();
        System.out.println("What is your guess for the coin flip? Heads (H) or Tails (T)? Make sure its capital otherwise it wont work.");
        String userCoinGuess = scanner.next();
        System.out.println("What is your guess on the spinner, red (r), green (g), blue (b), or yellow (y)? Make sure its capital otherwise it wont work.");
        String userSpinnerGuess = scanner.next();

        System.out.printf("You rolled a %d%n", userDiceGuess);
        if (Objects.equals(userCoinGuess, "T")) {
            System.out.println("You rolled Tails on the coin.");
        } else if (Objects.equals(userCoinGuess, "H")){
            System.out.println("You rolled Heads on the coin.");
        } else {
            System.out.println("You rolled nothing on the coin flip lmao. Please use either Heads (H) or Tails (T)");
        }
        if (Objects.equals(userSpinnerGuess, "R")) {
            System.out.println("You spun Red.\n");
        } else if (Objects.equals(userSpinnerGuess, "G")) {
            System.out.println("You spun Green.\n");
        } else if (Objects.equals(userSpinnerGuess, "B")) {
            System.out.println("You spun Blue.\n");
        } else if (Objects.equals(userSpinnerGuess, "Y")) {
            System.out.println("You spun Yellow.\n");
        } else {
            System.out.println("You spun nothing on the spinner lmao.\nTry guessing either red (r), green (g), blue (b), or yellow (y) next time.\n");
        }

        boolean CorrectDice = diceRoll == userDiceGuess;
        boolean CorrectCoin = coinFlip == 1 && userCoinGuess.equals("H") || coinFlip == 2 && userCoinGuess.equals("H");
        boolean CorrectSpinner = userSpinnerGuess.equals("R") && spinner == 1 ||
                userSpinnerGuess.equals("G") && spinner == 2 ||
                userSpinnerGuess.equals("B") && spinner == 3 ||
                userSpinnerGuess.equals("Y") && spinner == 4;

        if (CorrectDice && CorrectSpinner && CorrectCoin) {
            System.out.println("Wow you managed to get all of them correct. Congrats.");
        } else if (CorrectDice && CorrectSpinner) {
            System.out.println("You got the dice and spinner correct.");
        } else if (CorrectDice && CorrectCoin) {
            System.out.print("You got the dice and coin flip correct.");
        } else if (CorrectSpinner && CorrectCoin) {
            System.out.print("You got the spinner and coin flip correct.");
        } else if (CorrectDice) {
            System.out.print("You only got the dice correct.");
        } else if (CorrectSpinner) {
            System.out.print("You only got the spinner correct.");
        } else if (CorrectCoin) {
            System.out.print("You only got the coin flip correct.");
        } else if (!(CorrectCoin) && !(CorrectSpinner) && !(CorrectDice)) {
            System.out.print("Sorry, you somehow managed to get NOTHING correct.");
        }
    }

    public static int selectRandomInt (int a, int b) {
        return (int)(Math.random() * (b - a + 1)) + a;
    }
}
