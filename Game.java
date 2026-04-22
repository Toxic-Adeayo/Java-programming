import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        // DataType VariableName = Value;
        Scanner Input = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = Input.nextLine();
        System.out.println("Enter your age:");
        int age = Input.nextInt();
        System.out.println("Hi!"+name+ ",Welcome to Guess Number Game. You only have 3 chances of guessing the secret number");
        int secretNumber = (int) (Math.random() * 10) + 1;

        // first guess
        System.out.println("Now enter your guess:");
        int guess1 = Input.nextInt();
        if (guess1 > secretNumber) {
            System.out.println("Your guess is bigger " + name + ", two more tries");
        } else if (guess1 < secretNumber) {
            System.out.println("Your guess is smaller " + name + " , two more tries");
        } else {
            System.out.println(name + "Wow, Cheers to you, You are correct");
        }
        // Only continue if guess is wrong
        if (guess1 != secretNumber) {
             System.out.println("Enter your guess");
            int guess2 = Input.nextInt();
            if (guess2 > secretNumber) {
                System.out.println("Your guess is bigger " + name + ", one more try");
            } else if (guess2 < secretNumber) {
                System.out.println("Your guess is smaller " + name + " , one more try");
            } else {
                System.out.println(name + " Wow, Cheers to you, You are correct");
            }
            // if wrong
            if (guess2 != secretNumber) {
                System.out.println("Enter your guess");
                int guess3 = Input.nextInt();
                if (guess3 > secretNumber) {
                    System.out.println("Your guess is bigger " + name);
                } else if (guess3 < secretNumber) {
                    System.out.println("Your guess is smaller " + name);
                } else {
                    System.out.println("Wow " + name + ", Cheers to you, You are correct");
                }
                if (guess3 != secretNumber) {
                    System.out.println("Failed");
                    System.out.println(name + "! ,The secret number is " + secretNumber);

                }
            }
        }

    }
}