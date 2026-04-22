import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // DataType VariableName = Value;
        Scanner userInput = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = userInput.nextLine();
        System.out.println("Thank you! Now, supply your age:");
        int age = userInput.nextInt();
        if (age > 18) {
            System.out.println(name + " is an adult!");
        } else if (age >= 13 && age <= 19) {
            System.out.println(name + " is an teenager!");
        } else {
            System.out.println(name + " is a child!");
        }
        System.out.println("Hello World!" + name + " is a JAVA PROGRAMMER at age" + age);
    }
}

// PRIMITIVE DATA TYPE
// int
// float
// double
// boolean
// etc
// // NON-PRIMITIVE DATA TYPE
// String
// Array
// Object

// OPERATORS
// ASSIGNMENT OPERATORS: =
// ARITHMETIC OPERATORS: +-/ * %
// COMPARISON OPERATORS: >< >= <= ==
// LOGICAL OPERATORS: && ||

// CONDITIONAL STATEMENTS
