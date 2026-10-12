import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main () {
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I am thinking of a number between 1 and 100");

        System.out.println("""
            Select difficulty
                1. Easy (20 Chances)
                2. Medium (7 Chances)
                3. Hard (3 Chances)""");
        Scanner input = new Scanner(System.in);


        try {

            int chances = 0, number = 50;
            chances = input.nextInt();

            chances = switch (chances) {
                case 1 -> 20;
                case 2 -> 7;
                case 3 -> 3;
                default -> 7;
            };
            System.out.println("You'll have to guess it in " + chances + " chances");

            System.out.println("Guessing a target between 1 and 100");
            number = (int)(Math.random() * 100);

            while(chances > 0) {
                chances--;
                System.out.print("Guess the number ");
                int cur = input.nextInt();
                if(cur == number) {
                    System.out.println("Congrats, you won with " + chances + " chances left!");
                    return;
                } else if(cur > number) {
                    System.out.println("Go lower");
                } else {
                    System.out.println("Go higher");
                }
            }
            System.out.println("You lost!!!");
        } catch(InputMismatchException e) {
            System.out.println("Please enter an integer");
        } catch (Exception exception) {
            System.out.println("Well, something broke");
        } finally{
            input.close();
            System.out.println("Goodbye!");
        }
    }
}