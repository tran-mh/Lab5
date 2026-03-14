import java.util.Scanner;

/**
 * This is the Prime challenge of Lab 5.
 * 1) Get number from user.
 * 2) Test if the number is prime or not
 * 3) Display result.
 * 4) Ask the user if they want to calculate another number or not.
 * @author Megan Tran
 * @since 3/14/26
 * @version v1.0
 */
public class Prime
{
    public static void main (String[] args)
    {
        // Create Scanner object to read keyboard.
        Scanner keyboard = new Scanner(System.in);

        // Create vars.
        boolean isPrime;
        int number;
        String playAgain;

        do{
            // Get input from user.
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
            number = keyboard.nextInt();
            isPrime = testForPrime(number);

            // Display number and whether prime.
            if (isPrime)
                System.out.println(number + " is prime");
            else
                System.out.println(number + " is not prime");

            // Display message to test another number or not.
            System.out.print("Enter yes to test another number, no to quit. ");
            playAgain = keyboard.next();
        } while (playAgain.equalsIgnoreCase("yes"));
    }

    /**
     * Method for checking if number is a prime number
     * @param inNumber the user's input number
     * @return whether user's input number is prime or not
     */
    public static boolean testForPrime(int inNumber)
    {
        int inNumberSqRt;
        inNumberSqRt = (int)Math.sqrt(inNumber);
        boolean isPrimeMeth= true;
        for (int i=2;isPrimeMeth&&i<=inNumberSqRt;i++){
            if(inNumber%i==0)
                isPrimeMeth = false;
        }
        return isPrimeMeth;
    }
}
