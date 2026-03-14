import java.util.Scanner;

/**
 * This is the Falling Distance challenge of Lab 5.
 * 1) Ask user for number of seconds passed.
 * 2) Display the distance traveled according to input.
 * @author Megan Tran
 * @since 3/14/26
 * @version v1.0
 */
public class FallingDistance
{
    public static final double ACCELERATION = 9.8;
    public static void main (String[] args)
    {
        // Create Scanner object to read keyboard.
        Scanner keyboard = new Scanner(System.in);

        // Create vars for distance, number of seconds.
        double distance;
        int numOfSecs;

        // Display "Please enter how many seconds to compute".
        System.out.print("Please enter how many seconds to compute: ");
        numOfSecs = keyboard.nextInt();

        // Get input from user for numOfSecs.
        System.out.println("\nTime(secs)\tDistance(m)");
        System.out.println("==========\t===========");

        // for loop that runs for each second
        for (int i=1;i<=numOfSecs;i++){
            distance = getDistance(i);
            System.out.printf("%d\t\t%.1f\n",i,distance);
        }
    }

    /**
     * Method for distance based on seconds passed
     * @param sec Seconds passed
     * @return Distance based on number of seconds
     */
    public static double getDistance(int sec)
    {
        return 0.5*ACCELERATION*Math.pow(sec,2);
    }    
}