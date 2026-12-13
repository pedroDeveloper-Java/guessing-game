import static java.lang.System.out;
import java.util.Scanner;
import java.util.Random;

public class Guess {
    public void execute() {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        boolean running = true;

        int randomNumber = random.nextInt(10) + 1;

        int trying;
        do {
            try {
                out.print("Enter a number from 1-10: ");
                trying = sc.nextInt();

                if (trying == randomNumber) {
                    out.println("Congratulations!");
                    running = false;
                } else if (trying < randomNumber) {
                    out.println("The random number is greater than it.");
                } else {
                    out.println("The random number is smaller than it.");
                }
            } catch (java.util.InputMismatchException e) {
                out.println("Enter only integer numbers.");
                sc.nextLine();
            }
        }
        while (running);
        sc.close();
    }
}
