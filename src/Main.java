import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean game_over = true;
        System.out.println("Welcome to number guessing game");

        while(game_over) {
            int random_number = (int)(Math.random()*100);
            int guess_number = 0;
            while(true) {
                System.out.println("Guess a number between 1 and 100"+ random_number);

                if(!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Try again");
                    scanner.next();
                    continue;
                }

                guess_number = scanner.nextInt();
                if(guess_number != random_number) {
                    String result = random_number > guess_number ? "The number is higher than the random number" :  "The number is lower than the random number";
                    System.out.println(result);
                }
                System.out.println("Congrats you won!!!");
                break;
            }
            System.out.println("Would you like to play again?");
            System.out.println("Yes or no");
            String answer = scanner.next();
            game_over = answer.equalsIgnoreCase("Yes");
        }


    }
}