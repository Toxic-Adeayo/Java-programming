import java.util.Scanner;

public class AssGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int secretNumber = (int)(Math.random() * 100) + 1;

        // First guess
        System.out.print("Enter your guess: ");
        int guess1 = input.nextInt();

        if (guess1 > secretNumber) {
            System.out.println("Your guess is bigger");
        } else if (guess1 < secretNumber) {
            System.out.println("Your guess is lower");
        } else {
            System.out.println("Correct!");
        }

        // Only continue if first guess is wrong
        if (guess1 != secretNumber) {

            System.out.print("Enter your guess: ");
            int guess2 = input.nextInt();

            if (guess2 > secretNumber) {
                System.out.println("Your guess is bigger");
            } else if (guess2 < secretNumber) {
                System.out.println("Your guess is lower");
            } else {
                System.out.println("Correct!");
            }

            // Only continue if second guess is wrong
            if (guess2 != secretNumber) {

                System.out.print("Enter your guess: ");
                int guess3 = input.nextInt();

                if (guess3 > secretNumber) {
                    System.out.println("Your guess is bigger");
                } else if (guess3 < secretNumber) {
                    System.out.println("Your guess is lower");
                } else {
                    System.out.println("Correct!");
                }
                if (guess3 != secretNumber) {
                    System.out.println("You failed!");
                    System.out.println("The correct number was: " + secretNumber);
                }
            }
        }

        input.close();
    }
}